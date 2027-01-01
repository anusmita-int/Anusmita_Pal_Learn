package org.example.FactoryPattern.NotificationService;

public  abstract class NotificationCreator {
    private  String msg;
    NotificationCreator(String msg)
    {
        this.msg=msg;

    }
    public  void  createNotification(String msg)
    {
        System.out.println("msg");

    }

}
