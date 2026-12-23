package com.supermercado.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supermercado.api.models.ProductoModel;

public interface ProductoRepository extends JpaRepository<ProductoModel,Long>{
    public List<ProductoModel> findAll();
    public Optional<ProductoModel> findBynombre(String nombre);
    
}
