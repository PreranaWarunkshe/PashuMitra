package com.pashumitra.service;
import com.pashumitra.dto.AdminNotificationResponse;
import java.util.List;
public interface AdminNotificationService {

    List<AdminNotificationResponse> getAllNotifications();

    List<AdminNotificationResponse> getUnreadNotifications();

    long getUnreadCount();

    AdminNotificationResponse markAsRead(Long id);

    void markAllAsRead();

    AdminNotificationResponse createNotification(
            String title,
            String message,
            String type,
            Long referenceId
    );
}