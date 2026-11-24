package com.EEMP.userService.service;

import com.EEMP.userService.model.Usuario;
import com.EEMP.userService.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> findAll() {
        return repository.findAll();
    }

    public Optional<Usuario> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<Usuario> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    public Usuario save(Usuario usuario) {
        return repository.save(usuario);
    }

    public Optional<Usuario> update(Long id, Usuario datos) {
        return repository.findById(id).map(usuario -> {
            usuario.setNombre(datos.getNombre());
            usuario.setEmail(datos.getEmail());
            usuario.setCargo(datos.getCargo());
            if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
                usuario.setPassword(datos.getPassword());
            }
            usuario.setActivo(datos.isActivo());
            return repository.save(usuario);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    /** Login simple: email + password */
    public Optional<Usuario> login(String email, String password) {
        return repository.findByEmail(email)
                .filter(u -> u.isActivo())
                .filter(u -> u.getPassword() != null && u.getPassword().equals(password));
    }

    /** Registro: evita emails duplicados */
    public Optional<Usuario> registrar(Usuario usuario) {
        if (repository.existsByEmail(usuario.getEmail())) {
            return Optional.empty(); // ya existe
        }
        if (usuario.getCargo() == null || usuario.getCargo().isBlank()) {
            usuario.setCargo("solicitante");
        }
        usuario.setActivo(true);
        return Optional.of(repository.save(usuario));
    }
}