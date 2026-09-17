package com.pashumitra.dto;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminNotificationResponse {

    private Long id;

    private String title;

    private String message;

    private String type;

    /**
     * Related farmer/doctor/appointment ID.
     */
    private Long referenceId;

    /**
     * true  = notification is read
     * false = notification is unread
     */
    private Boolean read;

    /**
     * Notification creation date and time.
     */
    private LocalDateTime createdAt;
}