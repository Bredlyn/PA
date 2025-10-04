package com.example.perfumeria.Services;

import com.example.perfumeria.Entity.Producto;
import com.example.perfumeria.Entity.Proveedor;
import com.example.perfumeria.Repository.ProductoRepository;
import com.example.perfumeria.Repository.ProveedorRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
@Data
@Service

public class ProveedorService {
    @Autowired
    private ProveedorRepository proveedorRepository;

    @Autowired
    private ProductoRepository productoRepository;
    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }
    public void registrarProveedor(Proveedor proveedor) {

        proveedorRepository.save(proveedor);
        String nombreProducto = proveedor.getProducto().toLowerCase();
        proveedor.setProducto(nombreProducto);


        Optional<Producto> productoExistente = productoRepository.findByNombre(proveedor.getProducto());

        if (productoExistente.isPresent()) {
            Producto producto = productoExistente.get();
            producto.agregarStock(proveedor.getCantidadProducto());

            productoRepository.save(producto);
        } else {
            Producto nuevoProducto = new Producto();
            nuevoProducto.setNombre(proveedor.getProducto());
            nuevoProducto.setStock(proveedor.getCantidadProducto());
            nuevoProducto.setPrecio(BigDecimal.valueOf(proveedor.getPrecio()));
            productoRepository.save(nuevoProducto);
        }
    }
    public void eliminar(Long id) {
        proveedorRepository.deleteById(id);
    }
}
