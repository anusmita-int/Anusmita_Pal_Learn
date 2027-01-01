package org.example.FactoryPattern.NotificationService;

public class SmsService implements Notification{
    private final smsFormat smsFormat;

    public SmsService(smsFormat  smsFormat) {
        this.smsFormat = smsFormat;
    }

    @Override
    public String send(String message) {

        String formattedMessage = smsFormat.createFormat();

        System.out.println("Sending SMS: " + formattedMessage);

        return formattedMessage;
    }
    }

