package com.example.perfumeria.Controller;


import com.example.perfumeria.Entity.DetalleVenta;
import com.example.perfumeria.Services.DetalleVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/detalle-ventas")
public class DetalleVentaController {

    @Autowired
    private DetalleVentaService detalleVentaService;

    @GetMapping
    public Object listar(@RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR") && !rol.equals("VENDEDOR")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Acceso denegado. Solo ADMINISTRADOR o VENDEDOR pueden listar detalle de ventas.");
        }
        return detalleVentaService.listar();
    }

    @PostMapping
    public Object guardar(@RequestBody DetalleVenta detalleVenta, @RequestParam String rol) {
        if (!rol.equals("VENDEDOR")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Acceso denegado. Solo VENDEDOR puede registrar detalle de ventas.");
        }
        return detalleVentaService.guardar(detalleVenta);
    }

    @DeleteMapping("/{id}")
    public Object eliminar(@PathVariable Long id, @RequestParam String rol) {
        if (!rol.equals("ADMINISTRADOR")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Acceso denegado. Solo ADMINISTRADOR puede eliminar detalle de ventas.");
        }
        detalleVentaService.eliminar(id);
        return "Detalle de venta eliminado con éxito.";
    }
}
