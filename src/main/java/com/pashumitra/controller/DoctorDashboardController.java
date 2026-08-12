package com.pashumitra.controller;


import com.pashumitra.dto.AppointmentRequest;
import com.pashumitra.dto.AppointmentResponse;
import com.pashumitra.dto.DoctorDashboardResponse;
import com.pashumitra.dto.HealthRecordResponse;

import com.pashumitra.service.DoctorDashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorDashboardController {

    private final DoctorDashboardService doctorDashboardService;

    public DoctorDashboardController(
            DoctorDashboardService doctorDashboardService) {
        this.doctorDashboardService = doctorDashboardService;
    }
    // DOCTOR DASHBOARD
    @GetMapping("/dashboard")
    public ResponseEntity<DoctorDashboardResponse> getDashboard(
            Authentication authentication) {

        String doctorId = authentication.getName();

        return ResponseEntity.ok(
                doctorDashboardService.getDashboard(doctorId)
        );
    }
    // APPOINTMENTS
    // Get all appointments of logged-in doctor
    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponse>> getAppointments(
            Authentication authentication) {

        String doctorId = authentication.getName();

        return ResponseEntity.ok(
                doctorDashboardService.getAppointments(doctorId)
        );
    }


    // Get single appointment
    @GetMapping("/appointments/{appointmentId}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(
                doctorDashboardService.getAppointmentById(
                        appointmentId
                )
        );
    }
    // Accept appointment
    @PutMapping("/appointments/{appointmentId}/accept")
    public ResponseEntity<AppointmentResponse> acceptAppointment(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(
                doctorDashboardService.acceptAppointment(
                        appointmentId
                )
        );
    }

    @PutMapping("/appointments/{appointmentId}/reject")
    public ResponseEntity<AppointmentResponse> rejectAppointment(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(
                doctorDashboardService.rejectAppointment(
                        appointmentId
                )
        );
    }
    @PutMapping("/appointments/{appointmentId}/reschedule")
    public ResponseEntity<AppointmentResponse> rescheduleAppointment(
            @PathVariable Long appointmentId,
            @RequestBody AppointmentRequest request) {

        return ResponseEntity.ok(
                doctorDashboardService.rescheduleAppointment(
                        appointmentId,
                        request
                )
        );
    }
    @PutMapping("/appointments/{appointmentId}/complete")
    public ResponseEntity<AppointmentResponse> completeAppointment(
            @PathVariable Long appointmentId) {

        return ResponseEntity.ok(
                doctorDashboardService.completeAppointment(
                        appointmentId
                )
        );
    }
    // HEALTH RECORDS
    @GetMapping("/health-records")
    public ResponseEntity<List<HealthRecordResponse>> getHealthRecords(
            Authentication authentication) {

        String doctorId = authentication.getName();

        return ResponseEntity.ok(
                doctorDashboardService.getHealthRecords(
                        doctorId
                )
        );
    }
    // Get health records of a particular animal
    @GetMapping("/health-records/animal/{animalId}")
    public ResponseEntity<List<HealthRecordResponse>> getAnimalHealthRecords(
            @PathVariable Long animalId) {

        return ResponseEntity.ok(
                doctorDashboardService.getAnimalHealthRecords(
                        animalId
                )
        );
    }
    // PROFILE
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(
            Authentication authentication) {

        String doctorId = authentication.getName();

        return ResponseEntity.ok(
                doctorDashboardService.getProfile(
                        doctorId
                )
        );
    }
    // Update logged-in doctor's profile
    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(
            Authentication authentication,
            @RequestBody Object request) {

        String doctorId = authentication.getName();

        return ResponseEntity.ok(
                doctorDashboardService.updateProfile(
                        doctorId,
                        request
                )
        );
    }
}