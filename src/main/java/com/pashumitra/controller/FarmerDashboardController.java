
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

    // ================= Dashboard =================

    @GetMapping("/dashboard")
    public ResponseEntity<FarmerDashboardResponse> getDashboard(Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                farmerDashboardService.getDashboard(userId)
        );
    }

    // ================= Animal =================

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
//
//    @PostMapping("/vaccinations")
//    public ResponseEntity<ApiResponse> addVaccination(
//            @RequestBody VaccinationRequest request) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.addVaccination(request));
//    }
//
//    @GetMapping("/vaccinations")
//    public ResponseEntity<List<VaccinationResponse>> getVaccinations() {
//        return ResponseEntity.ok(
//                farmerDashboardService.getVaccinations());
//    }
//
//    @PutMapping("/vaccinations/{id}")
//    public ResponseEntity<ApiResponse> updateVaccination(
//            @PathVariable Long id,
//            @RequestBody VaccinationRequest request) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.updateVaccination(id, request));
//    }
//
//    @DeleteMapping("/vaccinations/{id}")
//    public ResponseEntity<ApiResponse> deleteVaccination(
//            @PathVariable Long id) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.deleteVaccination(id));
//    }
//
//    // Health History
//
//    @PostMapping("/health-history")
//    public ResponseEntity<ApiResponse> addHealthHistory(
//            @RequestBody HealthHistoryRequest request) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.addHealthHistory(request));
//    }
//
//    @GetMapping("/health-history")
//    public ResponseEntity<List<HealthHistoryResponse>> getHealthHistory() {
//        return ResponseEntity.ok(
//                farmerDashboardService.getHealthHistory());
//    }
//
//    // Reports
//
//    @GetMapping("/reports")
//    public ResponseEntity<List<ReportResponse>> getReports() {
//        return ResponseEntity.ok(
//                farmerDashboardService.getReports());
//    }
//
//    @GetMapping("/reports/{id}")
//    public ResponseEntity<ReportResponse> getReport(@PathVariable Long id) {
//        return ResponseEntity.ok(
//                farmerDashboardService.getReport(id));
//    }
//
//    // Profile
//
//    @GetMapping("/profile")
//    public ResponseEntity<ProfileResponse> getProfile() {
//        return ResponseEntity.ok(
//                farmerDashboardService.getProfile());
//    }
//
//    @PutMapping("/profile")
//    public ResponseEntity<ApiResponse> updateProfile(
//            @RequestBody ProfileRequest request) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.updateProfile(request));
//    }
//
//    @PutMapping("/change-password")
//    public ResponseEntity<ApiResponse> changePassword(
//            @RequestBody ChangePasswordRequest request) {
//
//        return ResponseEntity.ok(
//                farmerDashboardService.changePassword(request));
//    }
//
//    //  Notification
//
//    @GetMapping("/notifications")
//    public ResponseEntity<List<NotificationResponse>> getNotifications() {
//        return ResponseEntity.ok(
//                farmerDashboardService.getNotifications());
//    }
//
//    @PutMapping("/notifications/{id}/read")
//    public ResponseEntity<ApiResponse> markAsRead(@PathVariable Long id) {
//        return ResponseEntity.ok(
//                farmerDashboardService.markAsRead(id));
//    }
}