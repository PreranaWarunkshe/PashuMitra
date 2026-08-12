package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDashboardResponse {

    private String doctorName;

    private long todayAppointments;

    private long pendingAppointments;

    private long completedAppointments;

    private long totalPatients;

    private List<AppointmentResponse> upcomingAppointments;
}