package com.project.helpdesk.repositories;

import com.project.helpdesk.entities.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket,Long> {

    Optional<Ticket> findByEmail(String username);
}
