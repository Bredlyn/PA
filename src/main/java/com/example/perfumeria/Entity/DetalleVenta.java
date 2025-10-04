package com.example.perfumeria.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "venta_id")
    private Venta venta;

    @ManyToOne(optional = false)
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    // Constructor para facilitar creación

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    // Método para actualizar subtotal si cambian cantidad o precio
    public void actualizarSubtotal() {
        this.subtotal = precio.multiply(BigDecimal.valueOf(cantidad));
    }

    public int getCantidad() {
        return 0;
    }

    public Producto getProducto() {
        return null;
    }
}
