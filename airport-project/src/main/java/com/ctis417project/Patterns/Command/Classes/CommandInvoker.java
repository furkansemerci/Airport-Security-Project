package com.ctis417project.Patterns.Command.Classes;

import com.ctis417project.Patterns.Command.Interfaces.Command;

import java.util.Stack;

public class CommandInvoker {
    private Stack<Command> history =new Stack<>();
    private TicketManager manager;

    public CommandInvoker(TicketManager manager) {
        this.manager=manager;
    }

    public void assignTicket(int ticketId, String agent) {
        System.out.println("\n[COMMAND PATTERN]");
        Command cmd=new AssignTicketCommand(manager, ticketId, agent);
        cmd.execute();
        history.push(cmd);
    }
    public void resolveTicket(int ticketId){
        System.out.println("\n[COMMAND PATTERN]");
        Command cmd= new ResolveTicketCommand(manager, ticketId);
        cmd.execute();
        history.push(cmd);
    }

    public void undo(){
        System.out.println("\n[COMMAND PATTERN]");

        if(!history.isEmpty()){
            Command cmd=history.pop();
            cmd.undo();
            System.out.println("Undo complete");
        }
        else{
            System.out.println("Nothing to undo");
        }
    }
}
