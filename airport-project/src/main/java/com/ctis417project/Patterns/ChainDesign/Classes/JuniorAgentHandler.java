package com.ctis417project.Patterns.ChainDesign.Classes;

public class JuniorAgentHandler extends InquiryHandler {

    public String handle(String inquiry) {

        String lower = inquiry.toLowerCase();

        if(lower.contains("wheelchair") || lower.contains("assistance")){
            return "[JUNIOR AGENT] Request processed: Special assistance dispatched";
        }

        if(next != null){
            return next.handle(inquiry);
        }
        return "[JUNIOR AGENT] Escalating to senior management";
    }
}
