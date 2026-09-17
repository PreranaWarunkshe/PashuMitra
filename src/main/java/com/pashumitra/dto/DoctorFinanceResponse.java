package com.pashumitra.dto;

import com.pashumitra.entity.PaymentMethod;
import com.pashumitra.entity.PaymentStatus;
import com.pashumitra.entity.ServiceType;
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
public class DoctorFinanceResponse {

    private Long id;

    private Long doctorId;

    private Long appointmentId;

    private Long farmerId;
    private String farmerName;

    private Long animalId;
    private String animalName;

    private ServiceType serviceType;

    private BigDecimal amount;

    private PaymentStatus paymentStatus;

    private PaymentMethod paymentMethod;

    private LocalDate transactionDate;

    private String description;
}