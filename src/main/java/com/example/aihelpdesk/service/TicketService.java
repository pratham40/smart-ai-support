package com.example.aihelpdesk.service;

import com.example.aihelpdesk.entity.Ticket;
import com.example.aihelpdesk.repository.TicketRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Data
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    public Ticket createTicket(Ticket ticket){
        return ticketRepository.save(ticket);
    }


    public Ticket getTicket(Long ticketId){
        return ticketRepository.findById(ticketId).orElseThrow(()-> new RuntimeException("ticket not found"));
    }

    public Ticket getTicketByUsername(String username){
        return ticketRepository.findByUsername(username).orElse(null);
    }


    public Ticket updateTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }
}
