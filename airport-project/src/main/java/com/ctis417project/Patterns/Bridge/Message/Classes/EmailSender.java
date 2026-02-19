package com.ctis417project.Patterns.Bridge.Message.Classes;

import com.ctis417project.Patterns.Bridge.Message.Interfaces.MessageSender;

public class EmailSender implements MessageSender {
    public void send(String content) {
        System.out.println("  [EMAIL] " + content);
    }
}
