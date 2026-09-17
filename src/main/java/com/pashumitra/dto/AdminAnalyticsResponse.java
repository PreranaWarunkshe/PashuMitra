package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminAnalyticsResponse {
    private long totalUsers;
    private long totalFarmers;
    private long totalDoctors;
    private long totalAnimals;
    private long activeFarmers;
    private long activeDoctors;
    private long totalAppointments;

    private long pendingAppointments;
    private long acceptedAppointments;
    private long completedAppointments;
    private long cancelledAppointments;
}