package com.EEMP.userService.controller;

import com.EEMP.userService.dto.LoginRequest;
import com.EEMP.userService.model.Usuario;
import com.EEMP.userService.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // ---------- LISTAR ----------
    @GetMapping
    public List<Usuario> listar() {
        return service.findAll();
    }

    // ---------- OBTENER POR ID ----------
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- BUSCAR POR EMAIL ----------
    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario> porEmail(@PathVariable String email) {
        return service.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- LOGIN ----------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request.getEmail() == null || request.getPassword() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Email y password son obligatorios"));
        }

        return service.login(request.getEmail().trim().toLowerCase(), request.getPassword())
                .map(usuario -> {
                    // No devolver el password al frontend
                    usuario.setPassword(null);
                    return ResponseEntity.ok(usuario);
                })
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(null)); // o Map.of("error", "Credenciales inválidas")
    }

    // ---------- REGISTRO ----------
    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody Usuario usuario) {
        if (usuario.getEmail() == null || usuario.getPassword() == null || usuario.getNombre() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Nombre, email y password son obligatorios"));
        }

        usuario.setEmail(usuario.getEmail().trim().toLowerCase());

        return service.registrar(usuario)
                .map(creado -> {
                    creado.setPassword(null);
                    return ResponseEntity.status(HttpStatus.CREATED).body(creado);
                })
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(null)); // email ya existe
    }

    // ---------- CREAR (genérico, mantener por compatibilidad) ----------
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Usuario usuario) {
        return registro(usuario); // reutiliza la misma lógica
    }

    // ---------- ACTUALIZAR ----------
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario datos) {
        return service.update(id, datos)
                .map(u -> {
                    u.setPassword(null);
                    return ResponseEntity.ok(u);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- ELIMINAR ----------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}