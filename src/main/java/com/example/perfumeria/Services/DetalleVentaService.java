package com.example.perfumeria.Services;

import com.example.perfumeria.Entity.DetalleVenta;
import com.example.perfumeria.Repository.DetalleVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleVentaService {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    public List<DetalleVenta> listar() {
        return detalleVentaRepository.findAll();
    }

    public DetalleVenta guardar(DetalleVenta detalleVenta) {
        // Validar stock y descontar
        productoService.descontarStock(detalleVenta.getProducto().getId(), detalleVenta.getCantidad());

        // Calcular subtotal
        detalleVenta.actualizarSubtotal();

        // Guardar detalle de venta
        return detalleVentaRepository.save(detalleVenta);
    }

    public Optional<DetalleVenta> obtenerPorId(Long id) {
        return detalleVentaRepository.findById(id);
    }

    public void eliminar(Long id) {
        detalleVentaRepository.deleteById(id);
    }
}
