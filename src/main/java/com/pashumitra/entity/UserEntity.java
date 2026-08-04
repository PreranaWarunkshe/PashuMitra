
package com.pashumitra.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "user_id"),
                @UniqueConstraint(columnNames = "mobile"),
                @UniqueConstraint(columnNames = "email")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(
            name = "user_id",
            nullable = false,
            unique = true,
            updatable = false
    )
    private UUID userId;


    @Column(nullable = false)
    private String fullName;


    @Column(nullable = false, unique = true)
    private String mobile;


    @Column(nullable = false, unique = true)
    private String email;


    @Column(nullable = false)
    private String village;


    @Column(nullable = false)
    private String state;


    @Column(nullable = false)
    private String pincode;

    @Column(
            name = "keycloak_id",
            unique = true
    )
    private String keycloakId;


    @Column(nullable = true)
    private String password;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;


    @Column(nullable = false)
    private boolean active;


    @Column(nullable = false)
    private boolean deleted;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;


    @PrePersist
    public void prePersist() {

        if (userId == null) {
            userId = UUID.randomUUID();
        }

        active = true;
        deleted = false;
    }

}