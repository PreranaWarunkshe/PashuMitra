package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminDashboardResponse {

    private long totalUsers;

    private long totalFarmers;

    private long totalDoctors;

    private long activeFarmers;

    private long activeDoctors;

    private long totalAnimals;

    private long totalAppointments;
}