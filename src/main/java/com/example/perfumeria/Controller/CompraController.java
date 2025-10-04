package com.example.perfumeria.Controller;
import com.example.perfumeria.Entity.Compra;
import org.springframework.ui.Model;
import com.example.perfumeria.Services.ProductoService;
import com.example.perfumeria.Services.CompraService;
import com.example.perfumeria.Entity.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api/compras")
public class CompraController {

    @Autowired
    private CompraService compraService;

    @GetMapping
    public List<Compra> listarCompras() {
        return compraService.listarCompras();
    }

    @GetMapping("/{id}")
    public Optional<Compra> obtenerCompra(@PathVariable Long id) {
        return compraService.obtenerCompraPorId(id);
    }

    @PostMapping
    public Compra guardarCompra(@RequestBody Compra compra) {
        return compraService.guardarCompra(compra);
    }

    @DeleteMapping("/{id}")
    public String eliminarCompra(@PathVariable Long id) {
        compraService.eliminarCompra(id);
        return "Compra eliminada correctamente";
    }
}

