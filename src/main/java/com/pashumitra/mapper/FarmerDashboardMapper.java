package com.pashumitra.mapper;


import com.pashumitra.dto.*;
import com.pashumitra.entity.*;
import org.springframework.stereotype.Component;

@Component
public class FarmerDashboardMapper {

    //  Animal

    public AnimalResponse toAnimalResponse(AnimalEntity animal) {

        return AnimalResponse.builder()
                .id(animal.getId())
                .animalName(animal.getAnimalName())
                .animalType(animal.getAnimalType())
                .breed(animal.getBreed())
                .age(animal.getAge())
                .gender(animal.getGender())
                .weight(animal.getWeight())
                .color(animal.getColor())
                .tagNumber(animal.getTagNumber())
                .healthStatus(animal.getHealthStatus())
                .photoUrl(animal.getPhotoUrl())
                .farmerId(animal.getFarmer().getId())
                .farmerName(animal.getFarmer().getFullName())
                .build();
    }


    // Appointment

    public AppointmentResponse toAppointmentResponse(
            AppointmentEntity appointment) {

        return AppointmentResponse.builder()
                .id(appointment.getId())

                .farmerId(appointment.getFarmer().getId())
                .farmerName(appointment.getFarmer().getFullName())

                .doctorId(appointment.getDoctor().getId())
                .doctorName(appointment.getDoctor().getFullName())

                .animalId(appointment.getAnimal().getId())
                .animalName(appointment.getAnimal().getAnimalName())

                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .reason(appointment.getReason())
                .description(appointment.getDescription())
                .status(appointment.getStatus())

                .build();
    }


    //  Vaccination

    public VaccinationResponse toVaccinationResponse(
            VaccinationEntity vaccination) {

        return VaccinationResponse.builder()
                .id(vaccination.getId())

                .farmerId(vaccination.getFarmer().getId())
                .farmerName(vaccination.getFarmer().getFullName())

                .animalId(vaccination.getAnimal().getId())
                .animalName(vaccination.getAnimal().getAnimalName())

                .vaccineName(vaccination.getVaccineName())
                .vaccinationDate(vaccination.getVaccinationDate())
                .nextDueDate(vaccination.getNextDueDate())
                .veterinarianName(vaccination.getVeterinarianName())
                .remarks(vaccination.getRemarks())

                .build();
    }


    //  Health History

    public HealthHistoryResponse toHealthHistoryResponse(
            HealthHistoryEntity record) {

        return HealthHistoryResponse.builder()
                .id(record.getId())

                .animalId(record.getAnimal().getId())
                .animalName(record.getAnimal().getAnimalName())

                .disease(record.getDisease())
                .symptoms(record.getSymptoms())
                .diagnosis(record.getDiagnosis())
                .treatment(record.getTreatment())
                .medicine(record.getMedicine())
                .doctorName(record.getDoctorName())
                .visitDate(record.getVisitDate())
                .nextVisitDate(record.getNextVisitDate())
                .remarks(record.getRemarks())
                .createdAt(record.getCreatedAt())
                .updatedAt(record.getUpdatedAt())

                .build();
    }


    // Report

    public ReportResponse toReportResponse(
            ReportEntity report) {

        return ReportResponse.builder()
                .id(report.getId())

                .animalId(report.getAnimal().getId())
                .animalName(report.getAnimal().getAnimalName())

                .reportTitle(report.getReportTitle())
                .description(report.getDescription())
                .diagnosis(report.getDiagnosis())
                .treatment(report.getTreatment())
                .doctorName(report.getDoctorName())
                .fileUrl(report.getFileUrl())
                .reportDate(report.getReportDate())
                .remarks(report.getRemarks())

                .build();
    }


    //  Notification

    public NotificationResponse toNotificationResponse(
            NotificationEntity notification) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .isRead(notification.isRead())
                .createdAt(notification.getCreatedAt())

                .build();
    }


    // Profile

    public ProfileResponse toProfileResponse(
            UserEntity farmer) {

        return ProfileResponse.builder()
                .id(farmer.getId())
                .fullName(farmer.getFullName())
                .email(farmer.getEmail())
                .mobile(farmer.getMobile())
                .village(farmer.getVillage())
                .state(farmer.getState())
                .pincode(farmer.getPincode())
                .role(farmer.getRole())

                .build();
    }
    //  Dashboard
    public FarmerDashboardResponse toDashboardResponse(
            UserEntity farmer,
            Long totalAnimals) {

        return FarmerDashboardResponse.builder()
                .farmerId(farmer.getId())
                .farmerName(farmer.getFullName())
                .village(farmer.getVillage())
                .state(farmer.getState())
                .totalAnimals(totalAnimals)

                .build();
    }
}

