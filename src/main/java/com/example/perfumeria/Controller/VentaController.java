package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Cliente;
import com.example.perfumeria.Entity.DetalleVenta;
import com.example.perfumeria.Entity.Producto;
import com.example.perfumeria.Entity.Venta;
import com.example.perfumeria.Services.ClienteService;
import com.example.perfumeria.Services.DetalleVentaService;
import com.example.perfumeria.Services.ProductoService;
import com.example.perfumeria.Services.VentaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
@RequestMapping("/ventas")
public class VentaController {
    @Autowired
    private ClienteService clienteService;
    @Autowired
    private  DetalleVentaService detalleVentaService;
    @Autowired
    private  VentaService ventaService;
    @Autowired
    private  ProductoService productoService;

    public VentaController(VentaService ventaService, ProductoService productoService) {
        this.ventaService = ventaService;
        this.productoService = productoService;
    }

    @GetMapping
    public String listarVentas(Model model) {
        model.addAttribute("ventas", ventaService.listarVentas());
        return "ventas"; // nombre de la vista donde se listan las ventas
    }

    @GetMapping("/nueva")
    public String mostrarFormularioVenta(Model model, HttpSession session) {
        String rol = (String) session.getAttribute("rol");

        if ("VENDEDOR".equals(rol)) {
            model.addAttribute("venta", new Venta());
            model.addAttribute("productos", productoService.listar());
            return "venta_form"; // formulario para crear venta
        }
        return "redirect:/ventas"; // si no tiene permiso, redirige
    }

    @PostMapping("/guardar")
    public String guardarVenta(
            @RequestParam("cliente.id") Long clienteId,
            @RequestParam("producto.id") Long productoId,
            @RequestParam("cantidad") int cantidad,
            HttpSession session) {

        String rol = (String) session.getAttribute("rol");

        if ("VENDEDOR".equals(rol)) {
            // Crear nueva venta y asignar fecha actual
            Venta venta = new Venta();
            venta.setFecha(new java.util.Date());

            // Buscar cliente por id
            Cliente cliente = clienteService.obtenerPorId(clienteId)
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
            venta.setCliente(cliente);

            // Guardar venta primero para tener su id
            Venta ventaGuardada = ventaService.guardarVenta(venta);

            // Crear y guardar detalle de venta
            DetalleVenta detalle = new DetalleVenta();
            Producto producto = productoService.obtenerPorId(productoId)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setVenta(ventaGuardada);
            detalle.actualizarSubtotal();

            // Descontar stock y guardar
            producto.setStock(producto.getStock() - cantidad);
            productoService.guardar(producto);

            detalleVentaService.guardar(detalle);
        }

        return "redirect:/ventas";
    }


}
