package com.ctis417project.Patterns.Bridge;

import com.ctis417project.Patterns.Bridge.Message.Classes.EmailSender;
import com.ctis417project.Patterns.Bridge.Message.Classes.PagerSender;
import com.ctis417project.Patterns.Bridge.Message.Classes.SMSSender;
import com.ctis417project.Patterns.Bridge.Message.Interfaces.MessageSender;
import com.ctis417project.Patterns.Bridge.Sender.Classes.DailyReport;
import com.ctis417project.Patterns.Bridge.Sender.Classes.Message;
import com.ctis417project.Patterns.Bridge.Sender.Classes.UrgentAlert;

public class NotificationService {

    public void sendAlert(String text) {
        System.out.println("\n[BRIDGE PATTERN]");

        Message smsAlert= new UrgentAlert(new SMSSender(), text);
        Message emailAlert= new UrgentAlert(new EmailSender(), text);
        Message pagerAlert=new UrgentAlert(new PagerSender(), text);

        smsAlert.send();
        emailAlert.send();
        pagerAlert.send();
    }

    public void sendReport(String text, String channel) {
        System.out.println("\n[BRIDGE PATTERN]");

        MessageSender sender;
        if(channel.equalsIgnoreCase("sms")){
            sender=new SMSSender();
        }
        else if(channel.equalsIgnoreCase("email")){
            sender= new EmailSender();
        }
        else if(channel.equalsIgnoreCase("pager")){
            sender = new PagerSender();
        }
        else{
            System.out.println("Unknown channel");
            return;
        }

        Message report=new DailyReport(sender, text);
        report.send();
    }
}
