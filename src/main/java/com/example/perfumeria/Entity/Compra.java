package com.example.perfumeria.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Compra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    @ManyToOne(optional = false)
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleCompra> detalles = new ArrayList<>();


    public List<DetalleCompra> getDetalles() {
        return detalles;
    }

    // Método para agregar detalle de compra y mantener relación bidireccional
    public void agregarDetalle(DetalleCompra detalle) {
        detalles.add(detalle);
        detalle.setCompra(this);

    }

    // Puedes agregar métodos para remover detalles si quieres

}
