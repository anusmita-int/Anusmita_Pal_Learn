package org.example.FactoryPattern.NotificationService;

import java.lang.classfile.attribute.SyntheticAttribute;

public class smsFormat implements Format{
    private final SmsTemplete smsTemplate;

    public smsFormat(SmsTemplete smsTemplate) {
        this.smsTemplate = smsTemplate;
    }

    public String createFormat() {
        return "Sms"+smsTemplate.createTemple("SmsTemplete");
    }
}
