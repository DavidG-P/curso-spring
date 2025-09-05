package com.springboot.app.service;

import com.springboot.app.model.ProductoEntity;
import com.springboot.app.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductoServiceImpl implements ProductoService{

    @Autowired
    private ProductoRepository repository;

    @Override
    public List<ProductoEntity> obtenerTodos() {
        return this.repository.findAll();
    }
}
