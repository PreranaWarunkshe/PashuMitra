package com.pashumitra.controller;

import com.pashumitra.dto.AdminNotificationResponse;
import com.pashumitra.service.AdminNotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/admin/notifications")
@RequiredArgsConstructor
public class AdminNotificationController {

    private final AdminNotificationService adminNotificationService;

    @PostMapping
    public ResponseEntity<AdminNotificationResponse> createNotification(
            @RequestParam String title,
            @RequestParam String message,
            @RequestParam String type,
            @RequestParam(required = false) Long referenceId
    ) {

        return ResponseEntity.ok(adminNotificationService.createNotification(title, message, type, referenceId));
    }
    @GetMapping
    public ResponseEntity<List<AdminNotificationResponse>> getAllNotifications() {

        return ResponseEntity.ok(adminNotificationService.getAllNotifications());
    }

    @GetMapping("/unread")
    public ResponseEntity<List<AdminNotificationResponse>> getUnreadNotifications() {

        return ResponseEntity.ok(adminNotificationService.getUnreadNotifications());
    }

    @GetMapping("/unread-count")
    public ResponseEntity<Long> getUnreadNotificationCount() {

        return ResponseEntity.ok(adminNotificationService.getUnreadCount());
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<AdminNotificationResponse> markAsRead(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(adminNotificationService.markAsRead(id));
    }
    @PatchMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead() {
        adminNotificationService.markAllAsRead();
        return ResponseEntity.noContent().build();
    }
}