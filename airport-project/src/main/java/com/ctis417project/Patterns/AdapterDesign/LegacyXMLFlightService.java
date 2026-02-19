package com.ctis417project.Patterns.AdapterDesign;

public class LegacyXMLFlightService {
    public String getFlightData(String flightId) {
        return "<flight><id>" + flightId + "</id><status>On Time</status>" +
                "<gate>B12</gate><departure>14:30</departure></flight>";
    }
}
