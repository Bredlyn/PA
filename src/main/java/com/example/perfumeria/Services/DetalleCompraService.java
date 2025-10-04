package com.example.perfumeria.Services;

import com.example.perfumeria.Entity.DetalleCompra;
import com.example.perfumeria.Entity.DetalleVenta;
import com.example.perfumeria.Repository.DetalleCompraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DetalleCompraService {
    @Autowired
    private DetalleCompraRepository detalleCompraRepository;

    public List<DetalleCompra> listar() {
        return detalleCompraRepository.findAll();
    }

    public DetalleCompra guardar(DetalleCompra detalleCompra) {
        return detalleCompraRepository.save(detalleCompra);
    }

    public void eliminar(Long id) {
        detalleCompraRepository.deleteById(id);
    }
}
