package org.example.FactoryPattern.NotificationService;

public class EmailService implements Notification{
    public String send(String str)
    {
        return str;
    }
}
