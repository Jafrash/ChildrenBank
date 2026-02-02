package com.childbank.service;

public class ConsoleNotificationService implements NotificationService {
    @Override
    public void notify(String recipient, String message) {
        System.out.println("[Notification] to=" + recipient + " message=" + message);
    }
}
