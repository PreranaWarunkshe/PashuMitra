package com.pashumitra.controller;

import com.pashumitra.dto.AppointmentResponse;
import com.pashumitra.dto.DoctorDashboardResponse;
import com.pashumitra.dto.DoctorProfileRequest;
import com.pashumitra.dto.DoctorProfileResponse;
import com.pashumitra.dto.HealthHistoryResponse;
import com.pashumitra.dto.HealthReportResponse;
import com.pashumitra.service.DoctorDashboardService;

import org.springframework.http.ResponseEntity;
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

    // =========================================================
    // 1. DOCTOR DASHBOARD
    // =========================================================

    @GetMapping("/dashboard")
    public ResponseEntity<DoctorDashboardResponse> getDashboard() {

        return ResponseEntity.ok(
                doctorDashboardService.getDashboard()
        );
    }

    // =========================================================
    // 2. GET ALL APPOINTMENTS
    // =========================================================

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponse>> getAppointments() {

        return ResponseEntity.ok(
                doctorDashboardService.getAppointments()
        );
    }

    // =========================================================
    // 3. GET APPOINTMENT BY ID
    // =========================================================

    @GetMapping("/appointments/{id}")
    public ResponseEntity<AppointmentResponse> getAppointmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                doctorDashboardService.getAppointmentById(id)
        );
    }

    // =========================================================
    // 4. ACCEPT APPOINTMENT
    // =========================================================

    @PutMapping("/appointments/{id}/accept")
    public ResponseEntity<AppointmentResponse> acceptAppointment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                doctorDashboardService.acceptAppointment(id)
        );
    }

    // =========================================================
    // 5. REJECT APPOINTMENT
    // =========================================================

    @PutMapping("/appointments/{id}/reject")
    public ResponseEntity<AppointmentResponse> rejectAppointment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                doctorDashboardService.rejectAppointment(id)
        );
    }

    // =========================================================
    // 6. COMPLETE APPOINTMENT
    // =========================================================

    @PutMapping("/appointments/{id}/complete")
    public ResponseEntity<AppointmentResponse> completeAppointment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                doctorDashboardService.completeAppointment(id)
        );
    }

    // =========================================================
    // 7. GET ANIMAL DETAILS
    // =========================================================

    @GetMapping("/animals/{animalId}")
    public ResponseEntity<?> getAnimalDetails(
            @PathVariable Long animalId) {

        return ResponseEntity.ok(
                doctorDashboardService.getAnimalDetails(animalId)
        );
    }

    // =========================================================
    // 8. GET ANIMAL HEALTH HISTORY
    // =========================================================

    @GetMapping("/animals/{animalId}/health-history")
    public ResponseEntity<List<HealthHistoryResponse>> getHealthHistory(
            @PathVariable Long animalId) {

        return ResponseEntity.ok(
                doctorDashboardService.getHealthHistory(animalId)
        );
    }

    // =========================================================
    // 9. GET HEALTH REPORTS
    // =========================================================

    @GetMapping("/reports")
    public ResponseEntity<List<HealthReportResponse>> getHealthReports() {

        return ResponseEntity.ok(
                doctorDashboardService.getHealthReports()
        );
    }

    // =========================================================
    // 10. GET DOCTOR PROFILE
    // =========================================================

    @GetMapping("/profile")
    public ResponseEntity<DoctorProfileResponse> getProfile() {

        return ResponseEntity.ok(
                doctorDashboardService.getProfile()
        );
    }

    // =========================================================
    // 11. UPDATE DOCTOR PROFILE
    // =========================================================

    @PutMapping("/profile")
    public ResponseEntity<DoctorProfileResponse> updateProfile(
            @RequestBody DoctorProfileRequest request) {

        return ResponseEntity.ok(
                doctorDashboardService.updateProfile(request)
        );
    }
}