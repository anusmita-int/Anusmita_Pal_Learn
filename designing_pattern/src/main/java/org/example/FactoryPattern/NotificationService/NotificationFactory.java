package org.example.FactoryPattern.NotificationService;

public abstract class NotificationFactory {
    public abstract Notification createNotify();

    public void sendNotification(String message) {

        Notification notification = createNotify();

        notification.send(message);
    }
}
