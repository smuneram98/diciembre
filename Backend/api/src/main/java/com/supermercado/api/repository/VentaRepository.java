package com.supermercado.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supermercado.api.models.VentaModel;

public interface VentaRepository extends JpaRepository<VentaModel,Long>{
    
}
