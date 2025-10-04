package com.example.perfumeria.Repository;

import com.example.perfumeria.Entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    List<Proveedor> findByProducto(String producto);
}
