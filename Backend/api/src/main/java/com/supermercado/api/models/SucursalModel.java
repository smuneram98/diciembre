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

    public SucursalModel() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public List<VentaModel> getVentas() {
        return ventas;
    }

    public void setVentas(List<VentaModel> ventas) {
        this.ventas = ventas;
    }

    
}
