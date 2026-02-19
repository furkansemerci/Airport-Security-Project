package com.ctis417project.Patterns.IteratorDesign.Classes;

import com.ctis417project.Model.Ticket;
import com.ctis417project.Patterns.IteratorDesign.Interfaces.IncidentIterator;

import java.util.LinkedList;
import java.util.PriorityQueue;

public class TicketCollection {
    private PriorityQueue<Ticket> urgentTickets;
    private LinkedList<Ticket> generalTickets;
    private int ticketCounter = 100;

    public TicketCollection() {
        urgentTickets = new PriorityQueue<>((a, b) -> a.getId() - b.getId());
        generalTickets = new LinkedList<>();
    }

    public int createTicket(String description, String priority) {
        ticketCounter++;
        Ticket ticket = new Ticket(ticketCounter, description, priority);

        if(priority.equalsIgnoreCase("URGENT")){
            urgentTickets.add(ticket);
        }
        else{
            generalTickets.add(ticket);
        }

        return ticketCounter;
    }

    public IncidentIterator createIterator(){
        return new TicketCollectionIterator(
                new PriorityQueue<>(urgentTickets),
                new LinkedList<>(generalTickets)
        );
    }

    public void printAllTickets(){
        System.out.println("\n[ITERATOR PATTERN]");

        IncidentIterator iterator=createIterator();
        int count = 0;

        while (iterator.hasNext()) {
            Ticket ticket=iterator.next();
            System.out.println(ticket);
            count++;
        }
        System.out.println("Total: " + count);
    }
}