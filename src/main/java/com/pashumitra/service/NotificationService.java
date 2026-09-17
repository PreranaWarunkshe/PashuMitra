package com.pashumitra.service;

import com.pashumitra.dto.NotificationResponse;
import com.pashumitra.dto.NotificationResponse;

import java.util.List;

public interface NotificationService {

    // Create notification for a user
    NotificationResponse createNotification(
            Long userId,
            String title,
            String message
    );

    // Get all notifications of current user
    List<NotificationResponse> getMyNotifications();

    // Get unread notifications of current user
    List<NotificationResponse> getMyUnreadNotifications();

    // Mark notification as read
    NotificationResponse markAsRead(Long notificationId);
}
