package com.ctis417project.Patterns.Bridge.Sender.Classes;

import com.ctis417project.Patterns.Bridge.Message.Interfaces.MessageSender;

public class UrgentAlert extends Message {
    private String text;

    public UrgentAlert(MessageSender sender, String text) {
        super(sender);
        this.text = text;
    }

    public void send() {
        sender.send("URGENT: " + text);
    }
}