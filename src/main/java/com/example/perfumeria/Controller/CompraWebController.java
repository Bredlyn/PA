package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Compra;
import com.example.perfumeria.Entity.DetalleCompra;
import com.example.perfumeria.Services.CompraService;
import com.example.perfumeria.Services.ProductoService;
import com.example.perfumeria.Services.ProveedorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@Controller
@RequestMapping("/compras")
public class CompraWebController {

    private final CompraService compraService;
    private final ProductoService productoService;
    private final ProveedorService proveedorService;

    public CompraWebController(CompraService compraService,
                               ProductoService productoService,
                               ProveedorService proveedorService) {
        this.compraService = compraService;
        this.productoService = productoService;
        this.proveedorService = proveedorService;
    }

    // ✅ Listar compras (solo para ADMINISTRADOR)
    @GetMapping
    public String listarCompras(@RequestParam String rol, Model model) {
        if (!rol.equals("ADMINISTRADOR")) {
            return "errorAcceso";
        }
        model.addAttribute("compras", compraService.listarCompras());
        return "compras"; // vista de compras
    }

    // ✅ Mostrar formulario para registrar una compra manual (solo para ADMINISTRADOR)
    @GetMapping("/nuevo")
    public String mostrarFormularioCompra(@RequestParam String rol, Model model) {
        if (!rol.equals("ADMINISTRADOR")) {
            return "errorAcceso";
        }

        Compra compra = new Compra();
        compra.agregarDetalle(new DetalleCompra());

        model.addAttribute("compra", compra);
        model.addAttribute("productos", productoService.listar());
        model.addAttribute("proveedores", proveedorService.listar());
        model.addAttribute("rol", rol);

        return "compras_form";
    }

    // ✅ Guardar compra manual (solo para ADMINISTRADOR)
    @PostMapping("/guardar")
    public String guardarCompra(@ModelAttribute Compra compra, @RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR")) {
            return "errorAcceso";
        }

        compra.setFecha(new Date());

        // Actualizar stock de productos según los detalles de la compra
        for (DetalleCompra detalle : compra.getDetalles()) {
            Long idProducto = detalle.getProducto().getId();
            int cantidad = detalle.getCantidad();
            productoService.agregarStock(idProducto, cantidad);
        }

        compraService.guardarCompra(compra);

        return "redirect:/compras";
    }

    // ✅ Eliminar compra (solo para ADMINISTRADOR)
    @DeleteMapping("/{id}")
    public String eliminarCompra(@PathVariable Long id, @RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR")) {
            return "errorAcceso";
        }
        compraService.eliminarCompra(id);
        return "redirect:/compras";
    }
}
