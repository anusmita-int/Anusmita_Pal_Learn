package org.example.FactoryPattern.NotificationService;

public class WhatsappService implements Notification{

    @Override
    public String send(String str) {
       return str;
    }
}
