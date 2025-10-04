package com.example.perfumeria.data;

import com.example.perfumeria.model.Rol;
import com.example.perfumeria.model.Usuario;
import com.example.perfumeria.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if (!usuarioRepository.existsByUsername("admin")) {
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setEmail("admin@perfumeria.com");
            // La contraseña se hashea con BCrypt antes de guardarla
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setRoles(Set.of(Rol.ROLE_ADMIN, Rol.ROLE_USER));

            usuarioRepository.save(admin);
            System.out.println(">>> Usuario administrador 'admin' creado con contraseña '123456'");
        }
    }
}