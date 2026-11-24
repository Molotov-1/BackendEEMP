package com.EEMP.ticketService.repository;

import com.EEMP.ticketService.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findBySolicitanteId(Long solicitanteId);
    List<Ticket> findByAsignadoId(Long asignadoId);
    List<Ticket> findByEstado(String estado);
    List<Ticket> findByPrioridad(String prioridad);
}