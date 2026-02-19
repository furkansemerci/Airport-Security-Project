package com.ctis417project.Patterns.Command.Classes;

import com.ctis417project.Patterns.Command.Interfaces.Command;

public class AssignTicketCommand implements Command {
    private TicketManager manager;
    private int ticketId;
    private String agent;

    public AssignTicketCommand(TicketManager manager, int ticketId, String agent){
        this.manager= manager;
        this.ticketId=ticketId;
        this.agent=agent;
    }

    public void execute(){
        manager.assignTicket(ticketId, agent);
    }
    public void undo(){
        manager.unassignTicket(ticketId);
    }
}
