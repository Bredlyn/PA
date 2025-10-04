package com.example.perfumeria.Controller;

import com.example.perfumeria.Entity.Producto;
import com.example.perfumeria.Services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // Todos pueden listar
    @GetMapping("/productos")
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.listar();
        model.addAttribute("productos", productos);
        return "productos";
    }
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevoProducto(Model model) {
        model.addAttribute("producto", new Producto());
        return "producto_form";
    }

    @PostMapping
    public String guardar(@RequestParam String rol, @RequestBody Producto producto) {
        if (rol.equals("VENDEDOR") || rol.equals("ADMINISTRADOR")) {
            productoService.guardar(producto);
            return "Producto guardado correctamente";
        } else {
            return "No tienes permisos para guardar productos";
        }
    }

    //@DeleteMapping("/{id}")
     // public String eliminar (@RequestParam String rol, @PathVariable Long id) {
      //  if (rol.equals("ADMINISTRADOR")) {
        //    productoService.eliminar(id);
        //    return "Producto eliminado correctamente";
        //} else {
          //  return "No tienes permisos para eliminar productos";
        //}
    //}//
    @DeleteMapping("/productos/eliminar/{id}")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        // Lógica de eliminación usando el ID
        // productoService.eliminar(id);
        return ResponseEntity.ok("Producto eliminado con ID: " + id);
    }
}
