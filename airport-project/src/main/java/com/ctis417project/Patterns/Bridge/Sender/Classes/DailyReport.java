package com.ctis417project.Patterns.Bridge.Sender.Classes;

import com.ctis417project.Patterns.Bridge.Message.Interfaces.MessageSender;

public class DailyReport extends Message {
    private String text;

    public DailyReport(MessageSender sender, String text) {
        super(sender);
        this.text = text;
    }

    public void send() {
        sender.send("Report: " + text);
    }
}
