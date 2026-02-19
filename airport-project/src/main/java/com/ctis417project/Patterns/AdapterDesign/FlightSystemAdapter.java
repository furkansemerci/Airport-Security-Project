package com.ctis417project.Patterns.AdapterDesign;

public class FlightSystemAdapter {
    private LegacyXMLFlightService legacyService;

    public FlightSystemAdapter(LegacyXMLFlightService legacyService) {
        this.legacyService= legacyService;
    }
    public Flight getFlight(String flightId) {
        String xml = legacyService.getFlightData(flightId);

        String id = extractTag(xml, "id");
        String status = extractTag(xml, "status");
        String gate = extractTag(xml, "gate");
        String departure = extractTag(xml, "departure");
        return new Flight(id, status, gate, departure);
    }
    private String extractTag(String xml, String tag) {
        int start = xml.indexOf("<" + tag + ">") + tag.length() + 2;
        int end = xml.indexOf("</" + tag + ">");
        return xml.substring(start, end);
    }
}
