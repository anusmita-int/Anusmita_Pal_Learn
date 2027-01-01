package org.example.FactoryPattern.NotificationService;

public class SmsFactory extends NotificationFactory{
    @Override
    public Notification createNotify() {
        SmsTemplete smsTemplate =new SmsTemplete("Dear Customer, \" + message\n" +
                "                + \" Thank you for shopping with us!");
        smsFormat smsFormat = new smsFormat(smsTemplate);
        SmsService smsService = new SmsService(smsFormat);
        return smsService;

            }
}
