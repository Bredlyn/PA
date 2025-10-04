package com.example.perfumeria.Controller;

import com.example.perfumeria.Services.CompraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/detallecompra")
public class DetalleCompraWebController {

    @Autowired
    private CompraService compraService;

    @GetMapping("/{id}")
    public String verDetalleCompra(@PathVariable Long id, Model model) {
        return compraService.obtenerCompraPorId(id)
                .map(compra -> {
                    model.addAttribute("compra", compra);
                    return "DetalleCompra";
                })
                .orElse("redirect:/compras");
    }
}
