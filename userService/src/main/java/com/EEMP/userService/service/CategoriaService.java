package com.EEMP.userService.service;

import com.EEMP.userService.model.Categorias;
import com.EEMP.userService.repository.CategoriasRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriasRepository repository;

    public CategoriaService(CategoriasRepository repository) {
        this.repository = repository;
    }

    public List<Categorias> findAll() {
        return repository.findAll();
    }

    public Optional<Categorias> findById(Long id) {
        return repository.findById(id);
    }

    public Categorias save(Categorias categoria) {
        return repository.save(categoria);
    }

    public Optional<Categorias> update(Long id, Categorias datos) {
        return repository.findById(id).map(cat -> {
            cat.setNombre(datos.getNombre());
            cat.setDescripcion(datos.getDescripcion());
            return repository.save(cat);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}