package com.supermercado.api.models;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "sucursal")
public class SucursalModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ubicacion;

    @OneToMany(mappedBy = "sucursal")
    private List<VentaModel> ventas;

    
}
