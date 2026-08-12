package com.pashumitra.service;
import com.pashumitra.dto.AppointmentRequest;
import com.pashumitra.dto.AppointmentResponse;
import com.pashumitra.dto.DoctorDashboardResponse;
import com.pashumitra.dto.HealthRecordResponse;

import java.util.List;

public interface DoctorDashboardService {
    // DOCTOR DASHBOARD
    DoctorDashboardResponse getDashboard(String doctorId);

    // Get all appointments of doctor
    List<AppointmentResponse> getAppointments(String doctorId);

    // Get single appointment
    AppointmentResponse getAppointmentById(Long appointmentId);

    // Accept appointment
    AppointmentResponse acceptAppointment(Long appointmentId);

    // Reject appointment
    AppointmentResponse rejectAppointment(Long appointmentId);

    // Reschedule appointment
    AppointmentResponse rescheduleAppointment(
            Long appointmentId,
            AppointmentRequest request
    );

    // Complete appointment
    AppointmentResponse completeAppointment(Long appointmentId);

    // Get health records of logged-in doctor
    List<HealthRecordResponse> getHealthRecords(String doctorId);

    // Get health records of particular animal
    List<HealthRecordResponse> getAnimalHealthRecords(
            Long animalId
    );

    // Get doctor profile
    Object getProfile(String doctorId);

    // Update doctor profile
    Object updateProfile(
            String doctorId,
            Object request
    );
}