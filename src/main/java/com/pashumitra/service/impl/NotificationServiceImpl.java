package com.pashumitra.service.impl;

import com.pashumitra.dto.NotificationResponse;
import com.pashumitra.dto.NotificationResponse;
import com.pashumitra.entity.NotificationEntity;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.NotificationRepository;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.NotificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    private UserEntity getCurrentUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null || authentication.getName().isBlank()) {

            throw new RuntimeException("User is not authenticated");
        }

        String username = authentication.getName();

        return userRepository.findByEmail(username)
                .orElseGet(() -> userRepository.findByMobile(username).orElseThrow(() ->
                                        new RuntimeException("User not found")));
    }

    @Override
    public NotificationResponse createNotification(
            Long userId,
            String title,
            String message) {

        UserEntity user = userRepository.findByIdAndDeletedFalse(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        NotificationEntity notification = NotificationEntity.builder()
                        .user(user)
                        .title(title)
                        .message(message)
                        .isRead(false)
                        .deleted(false)
                        .build();

        NotificationEntity saved = notificationRepository.save(notification);

        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getMyNotifications() {

        UserEntity currentUser = getCurrentUser();

        return notificationRepository.findByUserAndDeletedFalseOrderByCreatedAtDesc(currentUser)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getMyUnreadNotifications() {

        UserEntity currentUser = getCurrentUser();

        return notificationRepository.findByUserAndIsReadFalseAndDeletedFalseOrderByCreatedAtDesc(currentUser)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public NotificationResponse markAsRead(Long notificationId) {

        UserEntity currentUser = getCurrentUser();

        NotificationEntity notification = notificationRepository.findById(notificationId)
                        .orElseThrow(() ->
                                new RuntimeException("Notification not found"));

        if (notification.getUser() == null || notification.getUser().getId() == null || !notification.getUser()
                        .getId().equals(currentUser.getId())) {

            throw new RuntimeException("You are not authorized to access this notification");
        }

        if (Boolean.TRUE.equals(notification.getDeleted())) {

            throw new RuntimeException("Notification not found");
        }
        notification.setRead(true);

        NotificationEntity updated = notificationRepository.save(notification);

        return mapToResponse(updated);
    }
    private NotificationResponse mapToResponse(NotificationEntity notification) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .isRead(notification.isRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}
