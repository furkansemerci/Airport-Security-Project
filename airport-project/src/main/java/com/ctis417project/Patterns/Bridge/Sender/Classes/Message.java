package com.ctis417project.Patterns.Bridge.Sender.Classes;

import com.ctis417project.Patterns.Bridge.Message.Interfaces.MessageSender;

public abstract class Message {
    protected MessageSender sender;

    public Message(MessageSender sender) {
        this.sender = sender;
    }

    public abstract void send();
}
