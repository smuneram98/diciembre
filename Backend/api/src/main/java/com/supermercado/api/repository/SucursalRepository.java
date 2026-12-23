package com.supermercado.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supermercado.api.models.SucursalModel;

public interface SucursalRepository extends JpaRepository<SucursalModel,Long>{
    
}
