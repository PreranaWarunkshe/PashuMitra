package com.pashumitra.controller;
import com.pashumitra.dto.NotificationRequest;
import com.pashumitra.dto.NotificationResponse;
import com.pashumitra.service.NotificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;
    // 1. CREATE NOTIFICATION
    @PostMapping
    public ResponseEntity<NotificationResponse> createNotification(
            @RequestBody NotificationRequest request) {

        return ResponseEntity.ok(
                notificationService.createNotification(
                        request.getUserId(),
                        request.getTitle(),
                        request.getMessage()
                )
        );
    }
    // 2. GET ALL MY NOTIFICATIONS
    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getMyNotifications() {

        return ResponseEntity.ok(
                notificationService.getMyNotifications()
        );
    }
    // 3. GET UNREAD NOTIFICATIONS
    @GetMapping("/unread")
    public ResponseEntity<List<NotificationResponse>> getMyUnreadNotifications() {

        return ResponseEntity.ok(
                notificationService.getMyUnreadNotifications()
        );
    }
    // 4. MARK NOTIFICATION AS READ
    @PutMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                notificationService.markAsRead(id)
        );
    }
}

