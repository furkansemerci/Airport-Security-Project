package com.ctis417project.Patterns.ChainDesign.Classes;

public class AutomatedBotHandler extends InquiryHandler {
    public String handle(String inquiry){

        String lower = inquiry.toLowerCase();

        if(lower.contains("lost") || lower.contains("luggage")) {
            return "[BOT] Automated response: Please proceed to baggage claim office, Terminal 2";
        }
        else if(lower.contains("gate") || lower.contains("flight")) {
            return "[BOT] Automated response: Check departure boards for gate information";
        }

        if(next != null) {
            return next.handle(inquiry);
        }
        return "[BOT] Unable to process. Escalating...";
    }
}

