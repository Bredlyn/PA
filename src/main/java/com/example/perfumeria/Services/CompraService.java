package com.example.perfumeria.Services;

import com.example.perfumeria.Entity.Compra;
import com.example.perfumeria.Entity.DetalleCompra;
import com.example.perfumeria.Entity.Producto;
import com.example.perfumeria.Repository.CompraRepository;
import com.example.perfumeria.Repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CompraService {

    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Compra> listarCompras() {
        return compraRepository.findAll();
    }

    public Optional<Compra> obtenerCompraPorId(Long id) {
        return compraRepository.findById(id);
    }

    @Transactional
    public Compra guardarCompra(Compra compra) {
        for (DetalleCompra detalle : compra.getDetalles()) {
            Producto producto = detalle.getProducto();
            Producto productoExistente = null;

            if (producto.getId() != null) {
                productoExistente = productoRepository.findById(producto.getId()).orElse(null);
            }

            if (productoExistente == null) {
                // Producto nuevo
                producto.setStock(detalle.getCantidad());
                productoRepository.save(producto);
                detalle.setProducto(producto);
            } else {
                // Actualizar stock y precio
                productoExistente.setStock(productoExistente.getStock() + detalle.getCantidad());
                productoExistente.setPrecio(detalle.getPrecio());
                productoRepository.save(productoExistente);
                detalle.setProducto(productoExistente);
            }

            BigDecimal subtotal = detalle.getPrecio().multiply(BigDecimal.valueOf(detalle.getCantidad()));
            detalle.setSubtotal(subtotal);
            detalle.setCompra(compra);
            detalle.setFecha(new Date());
        }

        return compraRepository.save(compra);
    }

    public void eliminarCompra(Long id) {
        compraRepository.deleteById(id);
    }
}
