package com.springboot.app.service;

import com.springboot.app.model.CategoriaEntity;
import com.springboot.app.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoriaServicelmpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public List<CategoriaEntity> obtenerTodos() {
        return this.categoriaRepository.findAll();
    }
}
