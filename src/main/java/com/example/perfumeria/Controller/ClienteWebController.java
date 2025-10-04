package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Cliente;
import com.example.perfumeria.Services.ClienteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

public class ClienteWebController {
    @Controller
    @RequestMapping("/clientes")
    public class ClienteWebController {

        @Autowired
        private ClienteService clienteService;

        @GetMapping
        public String listarClientes(Model model, HttpSession session) {
            model.addAttribute("clientes", clienteService.listar());
            return "clientes";  // Renderiza plantilla HTML en templates/clientes/lista.html
        }

        @GetMapping("/nuevo")
        public String mostrarFormularioNuevoCliente(Model model) {
            model.addAttribute("cliente", new Cliente());
            return "cliente_for";
        }

        @PostMapping
        public String guardarCliente(@ModelAttribute Cliente cliente) {
            clienteService.guardar(cliente);
            return "redirect:/clientes";
        }

        @GetMapping("/eliminar/{id}")
        public String eliminarCliente(@PathVariable Long id) {
            clienteService.eliminar(id);
            return "redirect:/clientes";
        }
    }

}
