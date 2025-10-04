package com.example.perfumeria.Repository;

import com.example.perfumeria.Entity.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
}
