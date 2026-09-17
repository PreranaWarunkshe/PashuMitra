package com.pashumitra.service.impl;
import com.pashumitra.dto.AdminNotificationResponse;
import com.pashumitra.entity.AdminNotificationEntity;
import com.pashumitra.repository.AdminNotificationRepository;
import com.pashumitra.service.AdminNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminNotificationServiceImpl implements AdminNotificationService {

    private final AdminNotificationRepository adminNotificationRepository;

    private static final Long DEFAULT_ADMIN_ID = 1L;

    @Override
    @Transactional(readOnly = true)
    public List<AdminNotificationResponse> getAllNotifications() {

        return adminNotificationRepository
                .findByAdminIdOrderByCreatedAtDesc(DEFAULT_ADMIN_ID)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminNotificationResponse> getUnreadNotifications() {

        return adminNotificationRepository
                .findByAdminIdAndReadFalseOrderByCreatedAtDesc(DEFAULT_ADMIN_ID)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadCount() {

        return adminNotificationRepository
                .countByAdminIdAndReadFalse(DEFAULT_ADMIN_ID);
    }

    @Override
    public AdminNotificationResponse markAsRead(Long id) {

        AdminNotificationEntity notification = adminNotificationRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Admin notification not found with id: " + id));

        if (!DEFAULT_ADMIN_ID.equals(notification.getAdminId())) {
            throw new RuntimeException("You are not authorized to update this notification");
        }

        notification.setRead(true);

        AdminNotificationEntity savedNotification = adminNotificationRepository.save(notification);

        return mapToResponse(savedNotification);
    }

    @Override
    public void markAllAsRead() {

        List<AdminNotificationEntity> notifications = adminNotificationRepository
                        .findByAdminIdAndReadFalseOrderByCreatedAtDesc(DEFAULT_ADMIN_ID);

        notifications.forEach(notification ->
                notification.setRead(true)
        );

        adminNotificationRepository.saveAll(notifications);
    }

    @Override
    public AdminNotificationResponse createNotification(
            String title,
            String message,
            String type,
            Long referenceId
    ) {

        AdminNotificationEntity notification = AdminNotificationEntity.builder()
                        .adminId(DEFAULT_ADMIN_ID)
                        .title(title)
                        .message(message)
                        .type(type)
                        .referenceId(referenceId)
                        .read(false)
                        .build();

        AdminNotificationEntity savedNotification = adminNotificationRepository.save(notification);

        return mapToResponse(savedNotification);
    }

    private AdminNotificationResponse mapToResponse(
            AdminNotificationEntity notification
    ) {
        return AdminNotificationResponse.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .type(notification.getType())
                .referenceId(notification.getReferenceId())
                .read(notification.getRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}