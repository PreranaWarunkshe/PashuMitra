package com.pashumitra.service;
public interface PushNotificationService {

    void sendPushNotification(
            Long userId,
            String title,
            String message,
            Long appointmentId
    );
}