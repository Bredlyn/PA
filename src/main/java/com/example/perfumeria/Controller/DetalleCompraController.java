package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.DetalleCompra;
import com.example.perfumeria.Entity.DetalleVenta;
import org.springframework.web.bind.annotation.*;
import com.example.perfumeria.Services.DetalleCompraService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
@RestController
@RequestMapping("/api/detalle-compras")
public class DetalleCompraController {

    @Autowired
    private DetalleCompraService detalleCompraService;

    // Listar Detalles de Compras (permitido para ADMINISTRADOR y VENDEDOR)
    @GetMapping
    public List<DetalleCompra> listar(@RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR") && !rol.equals("VENDEDOR")) {
            throw new RuntimeException("Acceso denegado: no tienes permisos para ver los detalles de compra.");
        }
        return detalleCompraService.listar();
    }

    // Guardar Detalle de Compra (solo ADMINISTRADOR)
    @PostMapping
    public DetalleCompra guardar(@RequestBody DetalleCompra detalleCompra, @RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR")) {
            throw new RuntimeException("Acceso denegado: solo el ADMINISTRADOR puede registrar detalles de compra.");
        }
        return detalleCompraService.guardar(detalleCompra);
    }

    // Eliminar Detalle de Compra (solo ADMINISTRADOR)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id, @RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR")) {
            throw new RuntimeException("Acceso denegado: solo el ADMINISTRADOR puede eliminar detalles de compra.");
        }
        detalleCompraService.eliminar(id);
    }
}
