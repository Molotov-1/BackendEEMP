package com.EEMP.ticketService.controller;

import com.EEMP.ticketService.model.Ticket;
import com.EEMP.ticketService.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*")
public class TicketController {

    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = service;
    }

    // ---------- LISTAR TODOS ----------
    @GetMapping
    public List<Ticket> listar() {
        return service.findAll();
    }

    // ---------- OBTENER POR ID ----------
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> obtener(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- CREAR ----------
    @PostMapping
    public Ticket crear(@RequestBody Ticket ticket) {
        return service.save(ticket);
    }

    // ---------- ACTUALIZAR COMPLETO ----------
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> actualizar(@PathVariable Long id, @RequestBody Ticket datos) {
        return service.update(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- CAMBIAR ESTADO ----------
    // Body: { "estado": "EN_PROCESO" }
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Ticket> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String estado = body.get("estado");
        if (estado == null || estado.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return service.cambiarEstado(id, estado)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- CAMBIAR PRIORIDAD (Admin) ----------
    // Body: { "prioridad": "ALTA" }
    @PatchMapping("/{id}/prioridad")
    public ResponseEntity<Ticket> cambiarPrioridad(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String prioridad = body.get("prioridad");
        if (prioridad == null || prioridad.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return service.cambiarPrioridad(id, prioridad)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- ASIGNAR RESPONSABLE ----------
    // Body: { "asignadoId": 3 }
    @PatchMapping("/{id}/asignar")
    public ResponseEntity<Ticket> asignar(@PathVariable Long id, @RequestBody Map<String, Long> body) {
        Long asignadoId = body.get("asignadoId");
        if (asignadoId == null) {
            return ResponseEntity.badRequest().build();
        }
        return service.asignar(id, asignadoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- POR SOLICITANTE (Docente ve los suyos) ----------
    @GetMapping("/solicitante/{id}")
    public List<Ticket> porSolicitante(@PathVariable Long id) {
        return service.findBySolicitante(id);
    }

    // ---------- POR ASIGNADO (Interno ve los suyos) ----------
    @GetMapping("/asignado/{id}")
    public List<Ticket> porAsignado(@PathVariable Long id) {
        return service.findByAsignado(id);
    }

    // ---------- POR ESTADO ----------
    @GetMapping("/estado/{estado}")
    public List<Ticket> porEstado(@PathVariable String estado) {
        return service.findByEstado(estado);
    }

    // ---------- ELIMINAR ----------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}