package com.EEMP.ticketService.service;

import com.EEMP.ticketService.model.Ticket;
import com.EEMP.ticketService.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public List<Ticket> findAll() {
        return repository.findAll();
    }

    public Optional<Ticket> findById(Long id) {
        return repository.findById(id);
    }

    public Ticket save(Ticket ticket) {
        return repository.save(ticket);
    }

    public Optional<Ticket> update(Long id, Ticket datos) {
        return repository.findById(id).map(ticket -> {
            if (datos.getTitulo() != null) ticket.setTitulo(datos.getTitulo());
            if (datos.getDescripcion() != null) ticket.setDescripcion(datos.getDescripcion());
            if (datos.getCategoriaId() != null) ticket.setCategoriaId(datos.getCategoriaId());
            if (datos.getUbicacionId() != null) ticket.setUbicacionId(datos.getUbicacionId());
            if (datos.getPrioridad() != null) ticket.setPrioridad(datos.getPrioridad());
            if (datos.getEstado() != null) ticket.setEstado(datos.getEstado());
            if (datos.getAsignadoId() != null) ticket.setAsignadoId(datos.getAsignadoId());
            if (datos.getFotoUrl() != null) ticket.setFotoUrl(datos.getFotoUrl());
            return repository.save(ticket);
        });
    }

    public Optional<Ticket> cambiarEstado(Long id, String nuevoEstado) {
        return repository.findById(id).map(ticket -> {
            ticket.setEstado(nuevoEstado);
            return repository.save(ticket);
        });
    }

    public Optional<Ticket> cambiarPrioridad(Long id, String nuevaPrioridad) {
        return repository.findById(id).map(ticket -> {
            ticket.setPrioridad(nuevaPrioridad);
            return repository.save(ticket);
        });
    }

    public Optional<Ticket> asignar(Long id, Long asignadoId) {
        return repository.findById(id).map(ticket -> {
            ticket.setAsignadoId(asignadoId);
            ticket.setEstado("ASIGNADO");
            return repository.save(ticket);
        });
    }

    public List<Ticket> findBySolicitante(Long id) {
        return repository.findBySolicitanteId(id);
    }

    public List<Ticket> findByAsignado(Long id) {
        return repository.findByAsignadoId(id);
    }

    public List<Ticket> findByEstado(String estado) {
        return repository.findByEstado(estado);
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}