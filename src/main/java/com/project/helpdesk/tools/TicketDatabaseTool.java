package com.project.helpdesk.tools;

import com.project.helpdesk.entities.Ticket;
import com.project.helpdesk.services.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {

    private final TicketService ticketService;

    @Tool(description = "This tool helps to create new ticket in database.")
    public Ticket createTicketTool(@ToolParam(description = "Ticket details for creating a new ticket.") Ticket ticket){
        return ticketService.createTicket(ticket);
    }

    @Tool(description = "This tool helps to get ticket by username.")
    public Ticket getTicketByUserName(@ToolParam(description = "username of the user of the ticket") String username){
        return ticketService.getTicketByUsername(username);
    }

    @Tool(description = "This tool helps to update ticket.")
    public Ticket updateTicket(@ToolParam(description = "new ticket detail with old ticket id") Ticket ticket){
        return ticketService.updateTicket(ticket);
    }

    @Tool(description = "This tool helps to get current system time.")
    public String getCurrentTime(){
        return String.valueOf(System.currentTimeMillis());
    }
}
