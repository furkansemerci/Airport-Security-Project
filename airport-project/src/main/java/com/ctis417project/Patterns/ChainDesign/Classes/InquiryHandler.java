package com.ctis417project.Patterns.ChainDesign.Classes;

abstract class InquiryHandler{
    protected InquiryHandler next;

    public void setNext(InquiryHandler handler){

        this.next = handler;
    }

    public abstract String handle(String inquiry);
}
