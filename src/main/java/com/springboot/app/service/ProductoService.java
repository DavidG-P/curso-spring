package com.springboot.app.service;

import com.springboot.app.model.ProductoEntity;

import java.util.List;

public interface ProductoService {
    List<ProductoEntity> obtenerTodos();
}
