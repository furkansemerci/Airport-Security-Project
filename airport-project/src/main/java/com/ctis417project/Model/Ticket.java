package com.ctis417project.Model;

public class Ticket {
    private int id;
    private String description;
    private String priority;

    public Ticket(int id, String description, String priority) {
        this.id = id;
        this.description = description;
        this.priority = priority;
    }
    public int getId(){
        return id;
    }


    @Override
    public String toString() {
        return String.format("Ticket #%d [%s]: %s", id, priority, description);
    }
}
