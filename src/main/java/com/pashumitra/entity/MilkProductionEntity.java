package com.pashumitra.entity;

import java.beans.Transient;
import jakarta.persistence.*;
        import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "milk_production",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_animal_date",
                        columnNames = {"animal_id", "production_date"}
                )
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkProductionEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Farmer's animal
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "animal_id", nullable = false)
    private AnimalEntity animal;

    // Date of milk production
    @Column(name = "production_date", nullable = false)
    private LocalDate productionDate;

    // Morning milk in liters
    @Column(name = "morning_liters", nullable = false)
    private Double morningLiters = 0.0;

    // Evening milk in liters
    @Column(name = "evening_liters", nullable = false)
    private Double eveningLiters = 0.0;

    // Record creation time
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Record update time
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();

        if (createdAt == null) {
            createdAt = now;
        }

        if (updatedAt == null) {
            updatedAt = now;
        }

        if (morningLiters == null) {
            morningLiters = 0.0;
        }

        if (eveningLiters == null) {
            eveningLiters = 0.0;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();

        if (morningLiters == null) {
            morningLiters = 0.0;
        }

        if (eveningLiters == null) {
            eveningLiters = 0.0;
        }
    }

    // Total milk for the day
    @Transient
    public Double getTotalLiters() {
        double morning = morningLiters != null ? morningLiters : 0.0;
        double evening = eveningLiters != null ? eveningLiters : 0.0;

        return morning + evening;
    }
}