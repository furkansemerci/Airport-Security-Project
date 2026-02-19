package com.ctis417project.Patterns.AdapterDesign;

public class Flight {
    private String id;
    private String status;
    private String gate;
    private String departure;

    public Flight(String id, String status, String gate, String departure) {
        this.id=id;
        this.status=status;
        this.gate =gate;
        this.departure= departure;
    }

    @Override
    public String toString() {
        return String.format("Flight %s | %s | Gate %s | %s", id, status, gate, departure);
    }
}
