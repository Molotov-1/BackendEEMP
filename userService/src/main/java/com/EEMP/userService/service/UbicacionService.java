package com.EEMP.userService.service;

import com.EEMP.userService.model.Ubicacion;
import com.EEMP.userService.repository.UbicacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UbicacionService {

    private final UbicacionRepository repository;

    public UbicacionService(UbicacionRepository repository) {
        this.repository = repository;
    }

    public List<Ubicacion> findAll() {
        return repository.findAll();
    }

    public Optional<Ubicacion> findById(Long id) {
        return repository.findById(id);
    }

    public Ubicacion save(Ubicacion ubicacion) {
        return repository.save(ubicacion);
    }

    public Optional<Ubicacion> update(Long id, Ubicacion datos) {
        return repository.findById(id).map(ub -> {
            ub.setNombre(datos.getNombre());
            ub.setEdificio(datos.getEdificio());
            return repository.save(ub);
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