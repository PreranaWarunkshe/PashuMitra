package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorFinanceAnalyticsResponse {

    // Daily earnings
    private List<DailyEarning> dailyEarnings;

    // Weekly earnings
    private List<WeeklyEarning> weeklyEarnings;

    // Monthly earnings
    private List<MonthlyEarning> monthlyEarnings;

    // Payment breakdown
    private BigDecimal paidAmount;
    private BigDecimal pendingAmount;
    private BigDecimal refundedAmount;

    // Service-wise earnings
    private Map<String, BigDecimal> serviceWiseEarnings;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DailyEarning {
        private String date;
        private BigDecimal amount;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class WeeklyEarning {
        private String week;
        private BigDecimal amount;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MonthlyEarning {
        private String month;
        private BigDecimal amount;
    }
}