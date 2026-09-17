package com.pashumitra.dto;

import com.pashumitra.entity.PaymentMethod;
import com.pashumitra.entity.PaymentStatus;
import com.pashumitra.entity.ServiceType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorFinanceRequest {

    private Long appointmentId;

    private Long farmerId;

    private String farmerName;

    private Long animalId;

    private String animalDetails;

    @NotNull(message = "Service type is required")
    private ServiceType serviceType;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotNull(message = "Payment status is required")
    private PaymentStatus paymentStatus;

    private PaymentMethod paymentMethod;

    @NotNull(message = "Transaction date is required")
    private LocalDate transactionDate;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
}