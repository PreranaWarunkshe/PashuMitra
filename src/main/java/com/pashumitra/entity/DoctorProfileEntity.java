package com.pashumitra.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "doctor_profiles",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "user_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One doctor profile belongs to one User
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private UserEntity doctor;

    // Professional details
    @Column(length = 500)
    private String photoUrl;

    @Column(nullable = false)
    private String degree;

    @Column(nullable = false)
    private String specialization;

    @Column(length = 1000)
    private String clinicName;

    @Column(length = 1000)
    private String clinicAddress;

    @Column(length = 100)
    private String clinicContact;

    @Column(length = 100)
    private String experience;

    @Column(length = 100)
    private String registrationNumber;

    @Column(length = 1000)
    private String about;

    @Column(nullable = false)
    @Builder.Default
    private Boolean available = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (available == null) {
            available = true;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}