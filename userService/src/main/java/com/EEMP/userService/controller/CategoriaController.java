package com.EEMP.userService.controller;

import com.EEMP.userService.model.Categorias;
import com.EEMP.userService.service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Categorias> listar() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categorias> obtener(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Categorias crear(@RequestBody Categorias categoria) {
        return service.save(categoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Categorias> actualizar(@PathVariable Long id, @RequestBody Categorias datos) {
        return service.update(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}