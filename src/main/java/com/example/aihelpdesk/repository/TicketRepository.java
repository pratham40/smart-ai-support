package com.example.aihelpdesk.repository;

import com.example.aihelpdesk.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket,Long> {


    Optional<Ticket> findByUsername(String username);




}
