package com.pashumitra.service;

import com.pashumitra.dto.*;

import java.util.List;

public interface FarmerDashboardService {

    // ================= Dashboard =================

    FarmerDashboardResponse getDashboard(String userId);

    // ================= Animal =================

    AnimalResponse addAnimal(String userId, AnimalRequest request);

    List<AnimalResponse> getAllAnimals(String userId);

    AnimalResponse getAnimalById(Long animalId);

    AnimalResponse updateAnimal(Long animalId, AnimalRequest request);

    ApiResponse deleteAnimal(Long animalId);


    // Appointment

    AppointmentResponse bookAppointment(String userId,
                                        AppointmentRequest request);

    List<AppointmentResponse> getAllAppointments(String userId);

    AppointmentResponse getAppointmentById(Long appointmentId);

    AppointmentResponse updateAppointment(Long appointmentId,
                                          AppointmentRequest request);

    ApiResponse cancelAppointment(Long appointmentId);

   // Vaccination

    VaccinationResponse addVaccination(String userId,
                                       VaccinationRequest request);

    List<VaccinationResponse> getAllVaccinations(String userId);

    VaccinationResponse getVaccinationById(Long vaccinationId);

    VaccinationResponse updateVaccination(Long vaccinationId,
                                          VaccinationRequest request);

    ApiResponse deleteVaccination(Long vaccinationId);

//    // Health History

    HealthHistoryResponse addHealthRecord(String userId, HealthHistoryRequest request);

    List<HealthHistoryResponse> getAllHealthRecords(String userId);

    HealthHistoryResponse getHealthRecordById(Long healthRecordId);

    HealthHistoryResponse updateHealthRecord(Long healthRecordId,
                                             HealthHistoryRequest request);

    ApiResponse deleteHealthRecord(Long healthRecordId);
//    // Reports

    List<ReportResponse> getReports(String userId);

    ReportResponse getReportById(Long reportId);

//    // Notifications

//    List<NotificationResponse> getNotifications(String userId);
//
//    ApiResponse markNotificationAsRead(Long notificationId);
//
//    ApiResponse deleteNotification(Long notificationId);

//    // Profile

    ProfileResponse getProfile(String userId);
    ProfileResponse updateProfile(String userId, ProfileRequest request);
    ApiResponse changePassword(String userId, ChangePasswordRequest request);
}