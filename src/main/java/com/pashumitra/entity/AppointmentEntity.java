package com.pashumitra.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // Farmer who booked appointment
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    private UserEntity farmer;


    // Doctor assigned for appointment
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private UserEntity doctor;


    // Animal for which appointment is booked
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private AnimalEntity animal;


    @Column(nullable = false)
    private LocalDate appointmentDate;


    @Column(nullable = false)
    private LocalTime appointmentTime;


    @Column(nullable = false)
    private String reason;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;


    @Column(nullable = false)
    private String description;


    @PrePersist
    public void prePersist() {

        if(status == null) {
            status = AppointmentStatus.PENDING;
        }
    }
}