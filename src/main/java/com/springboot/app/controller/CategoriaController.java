package com.springboot.app.controller;

import com.springboot.app.model.CategoriaEntity;
import com.springboot.app.model.ProductoEntity;
import com.springboot.app.service.CategoriaService;
import com.springboot.app.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/crud/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    @GetMapping
    public List<CategoriaEntity> obtenerTodos() {
        return this.service.obtenerTodos();
    }
}

