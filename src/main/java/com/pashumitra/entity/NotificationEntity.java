package com.pashumitra.entity;

import com.pashumitra.entity.UserEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Notification title
    private String title;

    // Doctor / Veterinarian name
    private String veterinarianName;

    // Notification message
    @Column(columnDefinition = "TEXT")
    private String message;

    // Notification type
    // APPOINTMENT_BOOKED
    // APPOINTMENT_ACCEPTED
    // APPOINTMENT_REJECTED
    // APPOINTMENT_COMPLETED
    @Column(length = 100)
    private String type;

    // Read / Unread status
    @Column(nullable = false)
    @Builder.Default
    private boolean isRead = false;

    // Notification created time
    @Column(nullable = false)
    private LocalDateTime createdAt;

    // Soft delete
    @Column(nullable = false)
    @Builder.Default
    private Boolean deleted = false;

    // Notification receiver
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @PrePersist
    public void prePersist() {

        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }

        // boolean ka default false already hai,
        // isliye yahan manually set karna zaruri nahi.
    }
}

