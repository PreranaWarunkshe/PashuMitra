package com.pashumitra.service;
import com.pashumitra.dto.AnimalResponse;
import com.pashumitra.dto.AppointmentResponse;
import com.pashumitra.dto.DoctorDashboardResponse;
import com.pashumitra.dto.DoctorProfileRequest;
import com.pashumitra.dto.DoctorProfileResponse;
import com.pashumitra.dto.HealthHistoryResponse;
import com.pashumitra.dto.HealthReportResponse;

import java.util.List;

public interface DoctorDashboardService {

    DoctorDashboardResponse getDashboard();

    List<AppointmentResponse> getAppointments();

    AppointmentResponse getAppointmentById(Long id);

    AppointmentResponse acceptAppointment(Long id);

    AppointmentResponse rejectAppointment(Long id);

    AppointmentResponse completeAppointment(Long id);

    AnimalResponse getAnimalDetails(Long animalId);

    List<HealthHistoryResponse> getHealthHistory(Long animalId);

    List<HealthReportResponse> getHealthReports();

    DoctorProfileResponse getProfile();

    DoctorProfileResponse updateProfile(DoctorProfileRequest request);
}