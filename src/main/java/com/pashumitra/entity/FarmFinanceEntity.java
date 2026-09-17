package com.pashumitra.entity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
@Table(name = "farm_finance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmFinanceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Farmer who owns this financial record
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    private UserEntity farmer;

    // Optional: particular animal related to this transaction
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id")
    private AnimalEntity animal;

    // INCOME or EXPENSE
    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false, length = 20)
    private TransactionType transactionType;

    // MILK_SALE, FEED, MEDICINE, VETERINARY, etc.
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 50)
    private FinanceCategory category;

    // Total amount
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    // Mainly useful for milk transactions
    private BigDecimal quantity;

    // Mainly useful for milk sale
    private BigDecimal rate;

    @Column(name = "transaction_date", nullable = false)
    private LocalDate transactionDate;

    @Column(length = 500)
    private String description;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}