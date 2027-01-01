package org.example.FactoryPattern.NotificationService;

public class SmsTemplete implements Templete{
     private  String templete;
    SmsTemplete(String templete) {
        this.templete = templete;
    }

    @Override
    public String createTemple(String str) {
        return str;
    }
}
