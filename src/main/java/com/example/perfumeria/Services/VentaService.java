package com.example.perfumeria.Services;

import com.example.perfumeria.Entity.DetalleVenta;
import com.example.perfumeria.Entity.Producto;
import com.example.perfumeria.Entity.Venta;
import com.example.perfumeria.Repository.DetalleVentaRepository;
import com.example.perfumeria.Repository.ProductoRepository;
import com.example.perfumeria.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VentaService {
    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    public Optional<Venta> obtenerVentaPorId(Long id) {
        return ventaRepository.findById(id);
    }

    public Venta guardarVenta(Venta venta, List<DetalleVenta> detalles) {
        // Guardar venta primero para generar el ID
        Venta ventaGuardada = ventaRepository.save(venta);

        for (DetalleVenta detalle : detalles) {
            // Validar existencia del producto
            Producto producto = productoRepository.findById(detalle.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + detalle.getProducto().getNombre()));

            // Validar stock
            if (producto.getStock() < detalle.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para " + producto.getNombre());
            }

            // Descontar stock
            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoRepository.save(producto);

            // Asignar la venta al detalle
            detalle.setVenta(ventaGuardada);

            // Calcular subtotal
            detalle.actualizarSubtotal();

            // Guardar detalle
            detalleVentaRepository.save(detalle);
        }

        return ventaGuardada;
    }
    public DetalleVenta guardarDetalle(DetalleVenta detalle) {
        return detalleVentaRepository.save(detalle);
    }


    public Venta guardarVenta(Venta venta) {
        return ventaRepository.save(venta);
    }


    public void eliminarVenta(Long id) {
        ventaRepository.deleteById(id);
    }
}
