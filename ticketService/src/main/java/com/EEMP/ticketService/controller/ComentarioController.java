package com.EEMP.ticketService.controller;

import com.EEMP.ticketService.model.Comentario;
import com.EEMP.ticketService.service.ComentarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comentarios")
@CrossOrigin(origins = "*")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Comentario> listar(@PathVariable Long ticketId) {
        return service.findByTicketId(ticketId);
    }

    @PostMapping
    public Comentario crear(@PathVariable Long ticketId, @RequestBody Comentario comentario) {
        comentario.setTicketId(ticketId);
        return service.save(comentario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}