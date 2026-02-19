package com.ctis417project.Patterns.Command.Classes;

import com.ctis417project.Patterns.Command.Interfaces.Command;

public class ResolveTicketCommand implements Command {
    private TicketManager manager;
    private int ticketId;

    public ResolveTicketCommand(TicketManager manager, int ticketId) {
        this.manager=manager;
        this.ticketId=ticketId;
    }
    public void execute() {
        manager.resolveTicket(ticketId);
    }


    public void undo() {
        manager.reopenTicket(ticketId);
    }
}
