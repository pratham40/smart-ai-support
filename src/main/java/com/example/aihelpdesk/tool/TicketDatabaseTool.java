package com.example.aihelpdesk.tool;

import com.example.aihelpdesk.entity.Ticket;
import com.example.aihelpdesk.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {

    private final TicketService ticketService;

    @Tool(description = "this tools help in creating new ticket in database")
    public Ticket createTicketTool(@ToolParam(description = "ticket details") Ticket ticket){
        return ticketService.createTicket(ticket);
    }


    @Tool(description = "this tools help in find ticket by username")
    public Ticket getTicketByUsername(@ToolParam(description = "username whose ticket is required") String username){
        return ticketService.getTicketByUsername(username);
    }

    @Tool(description = "this tools help in update ticket")
    public Ticket updateTicket(@ToolParam(description = "new ticket detail with id") Ticket ticket){
        return ticketService.updateTicket(ticket);
    }

    @Tool(description = "this tools help in get current system time")
    public String getCurrentTime() {
        return String.valueOf(System.currentTimeMillis());
    }


}
