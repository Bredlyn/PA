package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Usuario;
import com.example.perfumeria.Services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;
    @GetMapping("/")
    public String redirigirAlLogin() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String username,
                                @RequestParam String password,
                                Model model,
                                HttpSession session) {
        System.out.println("hey voy a iniciar");
        Usuario usuario = usuarioService.autenticarUsuario(username, password);
        String spagina = "";

        if (usuario != null) {
            model.addAttribute("usuario", usuario);

            session.setAttribute("rol", usuario.getRol());

            if (usuario.getRol().equals("ADMINISTRADOR")) {
                spagina = "menuAdministrador";

            } else if (usuario.getRol().equals("VENDEDOR")) {
                spagina = "menuVendedor";

            }
        } else {
            model.addAttribute("error", "Credenciales incorrectas");
            spagina = "login";
        }

        return spagina;
    }

}


