package com.ctis417project.Patterns.ChainDesign.Classes;

import java.util.List;

public class InquiryProcessor {
    private InquiryHandler chain;
    private boolean emergencyMode = false;
    private String currentChainOrder = "";


    public InquiryProcessor() {
        buildChain();
    }

    public void setEmergencyMode(boolean enabled){

        this.emergencyMode=enabled;
        buildChain();

        System.out.println("\n[CHAIN OF RESPONSIBILITY]");
        System.out.println("Emergency mode: " + (emergencyMode ? "ON" : "OFF"));
        System.out.println("Chain order: " + currentChainOrder);
    }

    private void buildChain() {
        AutomatedBotHandler bot=new AutomatedBotHandler();
        JuniorAgentHandler junior=new JuniorAgentHandler();
        SeniorManagerHandler senior = new SeniorManagerHandler();

        if(emergencyMode){
            chain=senior;
            senior.setNext(junior);
            junior.setNext(bot);
            currentChainOrder = "Senior->Junior->Bot";
        }
        else{
            List<InquiryHandler> handlers = new java.util.ArrayList<>();
            handlers.add(bot);
            handlers.add(junior);
            handlers.add(senior);

            java.util.Collections.shuffle(handlers);

            chain = handlers.get(0);
            handlers.get(0).setNext(handlers.get(1));
            handlers.get(1).setNext(handlers.get(2));
            currentChainOrder = getHandlerName(handlers.get(0)) + "->" +
                    getHandlerName(handlers.get(1)) + "->" +
                    getHandlerName(handlers.get(2));


        }
    }

    public void processInquiry(String inquiry) {
        System.out.println("\n[CHAIN OF RESPONSIBILITY]");
        System.out.println("Processing: " + inquiry);
        String response = chain.handle(inquiry);
        System.out.println(response);
    }

    private String getHandlerName(InquiryHandler handler){
        if(handler instanceof AutomatedBotHandler){
            return "Bot";
        }
        if(handler instanceof JuniorAgentHandler){
            return "Junior";
        }
        if (handler instanceof SeniorManagerHandler){
            return "Senior";
        }
        return "Unknown";
    }
}
