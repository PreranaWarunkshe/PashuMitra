
package com.pashumitra.controller;

import com.pashumitra.dto.*;
import com.pashumitra.service.FarmerDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmer")
@RequiredArgsConstructor
public class FarmerDashboardController {

    private final FarmerDashboardService farmerDashboardService;

    //  Dashboard

    @GetMapping("/dashboard")
    public ResponseEntity<FarmerDashboardResponse> getDashboard(Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getDashboard(userId)
        );
    }

    // Animal

    @PostMapping("/animals")
    public ResponseEntity<AnimalResponse> addAnimal(
            Authentication authentication,
            @RequestBody AnimalRequest request) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.addAnimal(userId, request)
        );
    }

    @GetMapping("/animals")
    public ResponseEntity<List<AnimalResponse>> getAllAnimals(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getAllAnimals(userId)
        );
    }

    @GetMapping("/animals/{id}")
    public ResponseEntity<AnimalResponse> getAnimalById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.getAnimalById(id)
        );
    }

    @PutMapping("/animals/{id}")
    public ResponseEntity<AnimalResponse> updateAnimal(
            @PathVariable Long id,
            @RequestBody AnimalRequest request) {

        return ResponseEntity.ok(
                farmerDashboardService.updateAnimal(id, request)
        );
    }

    @DeleteMapping("/animals/{id}")
    public ResponseEntity<ApiResponse> deleteAnimal(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.deleteAnimal(id)
        );
    }
    // Appointment
    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponse> bookAppointment(
            Authentication authentication,
            @RequestBody AppointmentRequest request) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.bookAppointment(userId, request)
        );
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentResponse>> getAppointments(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getAllAppointments(userId)
        );
    }

    @GetMapping("/appointments/{id}")
    public ResponseEntity<AppointmentResponse> getAppointment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.getAppointmentById(id)
        );
    }

    @PutMapping("/appointments/{id}")
    public ResponseEntity<AppointmentResponse> updateAppointment(
            @PathVariable Long id,
            @RequestBody AppointmentRequest request) {

        return ResponseEntity.ok(
                farmerDashboardService.updateAppointment(id, request)
        );
    }

    @DeleteMapping("/appointments/{id}")
    public ResponseEntity<ApiResponse> cancelAppointment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.cancelAppointment(id)
        );
    }
//    //  Vaccination

    @PostMapping("/vaccinations")
    public ResponseEntity<VaccinationResponse> addVaccination(
            Authentication authentication,
            @RequestBody VaccinationRequest request) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.addVaccination(userId, request)
        );
    }

    @GetMapping("/vaccinations")
    public ResponseEntity<List<VaccinationResponse>> getVaccinations(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getAllVaccinations(userId)
        );
    }

    @GetMapping("/vaccinations/{id}")
    public ResponseEntity<VaccinationResponse> getVaccination(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.getVaccinationById(id)
        );
    }

    @PutMapping("/vaccinations/{id}")
    public ResponseEntity<VaccinationResponse> updateVaccination(
            @PathVariable Long id,
            @RequestBody VaccinationRequest request) {

        return ResponseEntity.ok(
                farmerDashboardService.updateVaccination(id, request)
        );
    }

    @DeleteMapping("/vaccinations/{id}")
    public ResponseEntity<ApiResponse> deleteVaccination(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.deleteVaccination(id)
        );
    }

    // Health History
    @PostMapping("/health-history")
    public ResponseEntity<HealthHistoryResponse> addHealthRecord(
            Authentication authentication,
            @RequestBody HealthHistoryRequest request) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.addHealthRecord(userId, request)
        );
    }

    @GetMapping("/health-history")
    public ResponseEntity<List<HealthHistoryResponse>> getAllHealthRecords(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getAllHealthRecords(userId)
        );
    }
    @GetMapping("/health-history/{id}")
    public ResponseEntity<HealthHistoryResponse> getHealthRecordById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.getHealthRecordById(id)
        );
    }

    @PutMapping("/health-history/{id}")
    public ResponseEntity<HealthHistoryResponse> updateHealthRecord(
            @PathVariable Long id,
            @RequestBody HealthHistoryRequest request) {

        return ResponseEntity.ok(
                farmerDashboardService.updateHealthRecord(id, request)
        );
    }

    @DeleteMapping("/health-history/{id}")
    public ResponseEntity<ApiResponse> deleteHealthRecord(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmerDashboardService.deleteHealthRecord(id)
        );
    }
//    // Reports

    @GetMapping("/reports")
    public ResponseEntity<List<ReportResponse>> getAllReports(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getReports(userId)
        );
    }


    // Get Report By Id
    @GetMapping("/reports/{reportId}")
    public ResponseEntity<ReportResponse> getReportById(
            @PathVariable Long reportId) {

        return ResponseEntity.ok(
                farmerDashboardService.getReportById(reportId)
        );
    }

    // Profile
    @GetMapping("/profile")
    public ResponseEntity<ProfileResponse> getProfile(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getProfile(userId)
        );
    }


    // Update Profile
    @PutMapping("/profile")
    public ResponseEntity<ProfileResponse> updateProfile(
            Authentication authentication,
            @RequestBody ProfileRequest request) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.updateProfile(userId, request)
        );
    }

    // Change Password
    @PutMapping("/change-password")
    public ResponseEntity<ApiResponse> changePassword(
            Authentication authentication,
            @RequestBody ChangePasswordRequest request) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.changePassword(userId, request)
        );
    }
}
  //  Notification
//
//    @GetMapping("/notifications")
//    public ResponseEntity<List<NotificationResponse>> getNotifications(
//            Authentication authentication) {
//
//        String userId = authentication.getName();
//
//        return ResponseEntity.ok(
//                farmerDashboardService.getNotifications(userId)
//        );
//    }
//    // Mark Notification As Read
//    @PutMapping("/notifications/{id}/read")
//    public ResponseEntity<ApiResponse> markNotificationAsRead(
//            @PathVariable Long id) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.markNotificationAsRead(id)
//        );
//    }
//    // Delete Notification
//    @DeleteMapping("/notifications/{id}")
//    public ResponseEntity<ApiResponse> deleteNotification(
//            @PathVariable Long id) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.deleteNotification(id)
//        );
//    }
//}