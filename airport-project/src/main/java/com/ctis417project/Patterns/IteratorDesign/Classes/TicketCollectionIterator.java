package com.ctis417project.Patterns.IteratorDesign.Classes;

import com.ctis417project.Model.Ticket;
import com.ctis417project.Patterns.IteratorDesign.Interfaces.IncidentIterator;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

public class TicketCollectionIterator implements IncidentIterator {

    private List<Ticket> allTickets;
    private int position = 0;

    public TicketCollectionIterator(PriorityQueue<Ticket> urgent, LinkedList<Ticket> general){

        allTickets = new ArrayList<>();
        allTickets.addAll(urgent);
        allTickets.addAll(general);
    }

    public boolean hasNext() {
        return position < allTickets.size();
    }

    public Ticket next() {
        return allTickets.get(position++);
    }
}
