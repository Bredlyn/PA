package com.example.perfumeria.Controller;

import com.example.perfumeria.Services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductoWebController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/productos")
    public String verProductos(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "productos"; // nombre de la plantilla HTML
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }

}
