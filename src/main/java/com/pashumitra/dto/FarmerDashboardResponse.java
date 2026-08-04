package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerDashboardResponse {


    private Long farmerId;

    private String farmerName;

    private String village;

    private String state;


    private Long totalAnimals;

//    private Long totalAppointments;
//
//    private Long upcomingAppointments;
//
//    private Long totalVaccinations;
//
//    private Long pendingVaccinations;
//
//    private Long unreadNotifications;

}