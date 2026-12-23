package com.supermercado.api.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.supermercado.api.models.ProductoModel;
import com.supermercado.api.repository.ProductoRepository;

@Service
public class ProductoService {
    
    private final ProductoRepository productoRepository;

    ProductoService(ProductoRepository productoRepository){
        this.productoRepository=productoRepository;
    }

    public ProductoModel crear(ProductoModel producto){
        return productoRepository.save(producto);
    }

    public List<ProductoModel> listar(){
        return productoRepository.findAll();
    }

    public ProductoModel actualizar(ProductoModel producto,String nombre){

        ProductoModel prod=productoRepository.findBynombre(nombre).orElseThrow();

        prod.setPrecio(producto.getPrecio());
    
        return productoRepository.save(prod);
    }

    public void borrar(String nombre){

        ProductoModel prod=productoRepository.findBynombre(nombre).orElseThrow();
        
        productoRepository.deleteById(prod.getId());

    }
}
