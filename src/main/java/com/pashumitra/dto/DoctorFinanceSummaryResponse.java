package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorFinanceSummaryResponse {

    // Earnings
    private BigDecimal todayEarnings;
    private BigDecimal monthEarnings;
    private BigDecimal totalEarnings;

    // Payment
    private BigDecimal pendingPayments;
    private BigDecimal refundedAmount;

    // Consultation / Service statistics
    private long todayConsultations;
    private long monthConsultations;
    private long totalConsultations;

    // Average consultation/service fee
    private BigDecimal averageConsultationFee;

    // Previous month comparison
    private BigDecimal previousMonthEarnings;
    private BigDecimal earningsGrowthPercentage;
}