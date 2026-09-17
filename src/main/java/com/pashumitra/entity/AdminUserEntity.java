package com.pashumitra.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "admin_users",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_admin_email",
                        columnNames = "email"
                ),
                @UniqueConstraint(
                        name = "uk_admin_mobile",
                        columnNames = "mobile"
                ),
                @UniqueConstraint(
                        name = "uk_admin_id",
                        columnNames = "admin_id"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminUserEntity {

    // =========================================================
    // DATABASE PRIMARY KEY
    // =========================================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // =========================================================
    // ADMIN UUID
    // =========================================================

    @Column(
            name = "admin_id",
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID adminId;


    // =========================================================
    // ADMIN BASIC INFORMATION
    // =========================================================

    @Column(
            name = "full_name",
            nullable = false
    )
    private String fullName;


    @Column(
            nullable = false,
            unique = true
    )
    private String email;


    @Column(
            unique = true
    )
    private String mobile;


    // =========================================================
    // PASSWORD
    // =========================================================

    @Column(
            nullable = false
    )
    private String password;


    // =========================================================
    // ACCOUNT STATUS
    // =========================================================

    @Column(
            nullable = false
    )
    private boolean active = true;


    // =========================================================
    // LOGIN INFORMATION
    // =========================================================

    @Column(name = "last_login")
    private LocalDateTime lastLogin;


    // =========================================================
    // TIMESTAMPS
    // =========================================================

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private LocalDateTime createdAt;


    @Column(name = "updated_at")
    private LocalDateTime updatedAt;


    // =========================================================
    // BEFORE INSERT
    // =========================================================

    @PrePersist
    protected void onCreate() {

        // Generate UUID automatically
        if (adminId == null) {
            adminId = UUID.randomUUID();
        }

        // Set creation time
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }

        // Set update time
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }

        // New admin is active by default
        active = true;
    }


    // =========================================================
    // BEFORE UPDATE
    // =========================================================

    @PreUpdate
    protected void onUpdate() {

        updatedAt = LocalDateTime.now();
    }
}