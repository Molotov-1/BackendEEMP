package com.EEMP.ticketService.service;

import com.EEMP.ticketService.model.Comentario;
import com.EEMP.ticketService.repository.ComentarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComentarioService {

    private final ComentarioRepository repository;

    public ComentarioService(ComentarioRepository repository) {
        this.repository = repository;
    }

    public List<Comentario> findByTicketId(Long ticketId) {
        return repository.findByTicketId(ticketId);
    }

    public Comentario save(Comentario comentario) {
        return repository.save(comentario);
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}