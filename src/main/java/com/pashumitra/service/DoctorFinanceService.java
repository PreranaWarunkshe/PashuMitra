package com.pashumitra.service;

import com.pashumitra.dto.DoctorFinanceAnalyticsResponse;
import com.pashumitra.dto.DoctorFinanceRequest;
import com.pashumitra.dto.DoctorFinanceResponse;
import com.pashumitra.dto.DoctorFinanceSummaryResponse;
import com.pashumitra.entity.PaymentStatus;

import java.time.LocalDate;
import java.util.List;

public interface DoctorFinanceService {

    // Create new finance record
    DoctorFinanceResponse createFinance(DoctorFinanceRequest request);

    // Get all finance records of logged-in doctor
    List<DoctorFinanceResponse> getMyFinance();

    // Get single finance record
    DoctorFinanceResponse getFinanceById(Long id);
    void deleteFinance(Long id);

    // Update existing finance record
    DoctorFinanceResponse updateFinance(
            Long id,
            DoctorFinanceRequest request
    );

    // Update only payment status
    DoctorFinanceResponse updatePaymentStatus(
            Long id,
            PaymentStatus paymentStatus
    );

    // Finance summary
    DoctorFinanceSummaryResponse getFinanceSummary();

    // Payment / transaction history
    List<DoctorFinanceResponse> getPaymentHistory(
            PaymentStatus status,
            LocalDate startDate,
            LocalDate endDate
    );

    // Finance analytics
    DoctorFinanceAnalyticsResponse getAnalytics(
            LocalDate startDate,
            LocalDate endDate
    );
}