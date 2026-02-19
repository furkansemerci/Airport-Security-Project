package com.ctis417project.Patterns.Command.Classes;

import java.util.HashMap;
import java.util.Map;

public class TicketManager {
    private Map<Integer, String> assignments = new HashMap<>();
    private Map<Integer, String> statuses = new HashMap<>();

    public void assignTicket(int id, String agent) {
        assignments.put(id, agent);
        System.out.println("Assigned ticket #" + id + " to " + agent);
    }

    public void unassignTicket(int id) {
        assignments.remove(id);
        System.out.println("Unassigned ticket #" + id);
    }

    public void resolveTicket(int id) {
        statuses.put(id, "RESOLVED");
        System.out.println("Resolved ticket #" + id);
    }

    public void reopenTicket(int id) {
        statuses.put(id, "OPEN");
        System.out.println("Reopened ticket #" + id);
    }
}
