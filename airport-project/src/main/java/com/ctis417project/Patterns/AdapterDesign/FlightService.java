package com.ctis417project.Patterns.AdapterDesign;

public class FlightService {
    private FlightSystemAdapter adapter;
    public FlightService() {
        this.adapter= new FlightSystemAdapter(new LegacyXMLFlightService());
    }
    public void verifyFlight(String flightId) {
        System.out.println("\n[ADAPTER PATTERN]");
        Flight flight = adapter.getFlight(flightId);
        System.out.println(flight);
    }
}
