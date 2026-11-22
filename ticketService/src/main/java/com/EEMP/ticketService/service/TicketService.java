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
            ticket.setTitulo(datos.getTitulo());
            ticket.setDescripcion(datos.getDescripcion());
            ticket.setCategoriaId(datos.getCategoriaId());
            ticket.setUbicacionId(datos.getUbicacionId());
            ticket.setPrioridad(datos.getPrioridad());
            ticket.setEstado(datos.getEstado());
            ticket.setAsignadoId(datos.getAsignadoId());
            ticket.setFotoUrl(datos.getFotoUrl());
            return repository.save(ticket);
        });
    }

    public Optional<Ticket> cambiarEstado(Long id, String nuevoEstado) {
        return repository.findById(id).map(ticket -> {
            ticket.setEstado(nuevoEstado);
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

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}