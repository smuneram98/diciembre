package com.supermercado.api.models;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "venta")
public class VentaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private SucursalModel sucursal;

    @OneToMany(mappedBy = "venta")
    private List<ProductoModel> productos;
}
