package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Proveedor;
import com.example.perfumeria.Services.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {
    @Autowired
    private ProveedorService proveedorService;

    @GetMapping
    public List<Proveedor> listarProveedores() {
        return proveedorService.listar();
    }

    @PostMapping
    public void guardar(@RequestBody Proveedor proveedor) {
         proveedorService.registrarProveedor(proveedor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        proveedorService.eliminar(id);
    }
}
