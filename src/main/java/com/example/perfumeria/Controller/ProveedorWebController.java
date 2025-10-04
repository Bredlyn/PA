package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Compra;
import com.example.perfumeria.Entity.DetalleCompra;
import com.example.perfumeria.Entity.Producto;
import com.example.perfumeria.Entity.Proveedor;
import com.example.perfumeria.Services.CompraService;
import com.example.perfumeria.Services.ProductoService;
import com.example.perfumeria.Services.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;

@Controller
public class ProveedorWebController {

    @Autowired
    private ProveedorService proveedorService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CompraService compraService;

    @GetMapping("/proveedores")
    public String verProveedores(Model model) {
        model.addAttribute("proveedores", proveedorService.listar());
        return "proveedores";
    }

    @GetMapping("/proveedores/nuevo")
    public String mostrarFormularioProveedor(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return "proveedores_form";
    }

    @PostMapping("/proveedores/guardar")
    public String guardarProveedor(
            @ModelAttribute Proveedor proveedor,
            @RequestParam String nombreProducto,
            @RequestParam int cantidadProducto,
            @RequestParam BigDecimal precioUnitario,
            @RequestParam String rol) {

        if (!rol.equals("ADMINISTRADOR")) {
            return "errorAcceso";
        }

        // Guardar proveedor
        proveedorService.registrarProveedor(proveedor);

        // Crear y guardar producto
        Producto producto = new Producto();
        producto.setNombre(nombreProducto);
        producto.setStock(cantidadProducto);
        productoService.guardar(producto);

        // Crear compra
        Compra compra = new Compra();
        compra.setFecha(new Date());
        compra.setProveedor(proveedor);

        // Crear detalle compra
        DetalleCompra detalle = new DetalleCompra();
        detalle.setProducto(producto);
        detalle.setCantidad(cantidadProducto);
        detalle.setPrecio(precioUnitario);
        detalle.actualizarSubtotal();

        // Relacionar detalle a compra
        compra.agregarDetalle(detalle);

        // Guardar compra
        compraService.guardarCompra(compra);

        // Actualizar stock producto
        productoService.agregarStock(producto.getId(), cantidadProducto);

        return "redirect:/proveedores";
    }

    @GetMapping("/proveedores/eliminar/{id}")
    public String eliminarProveedor(@PathVariable Long id) {
        proveedorService.eliminar(id);
        return "redirect:/proveedores";
    }
}