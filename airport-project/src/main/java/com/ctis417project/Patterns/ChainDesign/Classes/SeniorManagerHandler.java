package com.ctis417project.Patterns.ChainDesign.Classes;

public class SeniorManagerHandler extends InquiryHandler {

    public String handle(String inquiry){

        return "[SENIOR MANAGER] Inquiry handled personally: " + inquiry;
    }
}
