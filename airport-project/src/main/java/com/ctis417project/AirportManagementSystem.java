package com.ctis417project;

import com.ctis417project.Patterns.AdapterDesign.FlightService;
import com.ctis417project.Patterns.Bridge.NotificationService;
import com.ctis417project.Patterns.ChainDesign.Classes.InquiryProcessor;
import com.ctis417project.Patterns.Command.Classes.CommandInvoker;
import com.ctis417project.Patterns.Command.Classes.TicketManager;
import com.ctis417project.Patterns.FactoryDesign.Classes.IncidentResourceManager;
import com.ctis417project.Patterns.IteratorDesign.Classes.TicketCollection;

import java.util.Scanner;

public class AirportManagementSystem {
    private IncidentResourceManager incidentManager;
    private TicketCollection ticketCollection;
    private InquiryProcessor inquiryProcessor;
    private CommandInvoker commandInvoker;
    private NotificationService notificationService;
    private FlightService flightService;

    public AirportManagementSystem() {
        incidentManager = new IncidentResourceManager();
        ticketCollection = new TicketCollection();
        inquiryProcessor = new InquiryProcessor();
        commandInvoker = new CommandInvoker(new TicketManager());
        notificationService = new NotificationService();
        flightService = new FlightService();
    }

    public void run() {
        System.out.println("   AIRPORT CUSTOMER SERVICE & INCIDENT MANAGEMENT SYSTEM  \n");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String[] parts = input.split(" ", 2);
            String command = parts[0];
            String args = parts.length > 1 ? parts[1] : "";

            switch(command) {
                case "create-incident":
                    incidentManager.createIncident(args);
                    break;

                case "create-ticket":
                    int id = ticketCollection.createTicket(args, "NORMAL");
                    System.out.println("Created ticket #" + id);
                    break;

                case "assign-ticket":
                    String[] assignArgs = args.split(" ");
                    commandInvoker.assignTicket(Integer.parseInt(assignArgs[0]), assignArgs[1]);
                    break;

                case "resolve-ticket":
                    commandInvoker.resolveTicket(Integer.parseInt(args));
                    break;

                case "undo":
                    commandInvoker.undo();
                    break;

                case "print-tickets":
                    ticketCollection.printAllTickets();
                    break;

                case "inquiry":
                    inquiryProcessor.processInquiry(args);
                    break;

                case "alert":
                    notificationService.sendAlert(args);
                    break;

                case "report":
                    String[] reportArgs = args.split(" ", 2);
                    notificationService.sendReport(reportArgs[1], reportArgs[0]);
                    break;

                case "verify-flight":
                    flightService.verifyFlight(args);
                    break;

                case "emergency":
                    inquiryProcessor.setEmergencyMode(args.equalsIgnoreCase("on"));
                    break;

                default:
                    System.out.println("Unknown command");
            }

            System.out.println();
        }

        scanner.close();
    }
}
