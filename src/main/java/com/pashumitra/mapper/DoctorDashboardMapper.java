package com.pashumitra.mapper;

import com.pashumitra.dto.AnimalResponse;
import com.pashumitra.dto.AppointmentResponse;
import com.pashumitra.dto.DoctorProfileResponse;
import com.pashumitra.dto.HealthHistoryResponse;
import com.pashumitra.dto.HealthReportResponse;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.AppointmentEntity;
import com.pashumitra.entity.DoctorProfileEntity;
import com.pashumitra.entity.HealthHistoryEntity;
import com.pashumitra.entity.ReportEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class DoctorDashboardMapper {

    public AppointmentResponse mapAppointment(AppointmentEntity appointment) {
        UserEntity farmer = appointment.getFarmer();
        UserEntity doctor = appointment.getDoctor();
        AnimalEntity animal = appointment.getAnimal();

        return AppointmentResponse.builder()
                .id(appointment.getId())
                .farmerId(farmer != null ? farmer.getId() : null)
                .farmerName(farmer != null ? farmer.getFullName() : null)
                .doctorId(doctor != null ? doctor.getId() : null)
                .doctorName(doctor != null ? doctor.getFullName() : null)
                .animalId(animal != null ? animal.getId() : null)
                .animalName(animal != null ? animal.getAnimalName() : null)
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .reason(appointment.getReason())
                .description(appointment.getDescription())
                .status(appointment.getStatus())
                .build();
    }

    public AnimalResponse mapAnimal(AnimalEntity animal) {
        return AnimalResponse.builder()
                .id(animal.getId())
                .animalName(animal.getAnimalName())
                .animalType(animal.getAnimalType())
                .breed(animal.getBreed())
                .age(animal.getAge())
                .gender(animal.getGender())
                .weight(animal.getWeight())
                .tagNumber(animal.getTagNumber())
                .healthStatus(animal.getHealthStatus())
                .photoUrl(animal.getPhotoUrl())
                .build();
    }

    public HealthHistoryResponse mapHealthHistory(
            HealthHistoryEntity history) {

        AnimalEntity animal = history.getAnimal();

        return HealthHistoryResponse.builder()
                .id(history.getId())
                .animalId(animal != null ? animal.getId() : null)
                .animalName(animal != null ? animal.getAnimalName() : null)
                .disease(history.getDisease())
                .symptoms(history.getSymptoms())
                .diagnosis(history.getDiagnosis())
                .treatment(history.getTreatment())
                .medicine(history.getMedicine())
                .doctorName(history.getDoctorName())
                .visitDate(history.getVisitDate())
                .nextVisitDate(history.getNextVisitDate())
                .remarks(history.getRemarks())
                .createdAt(history.getCreatedAt())
                .updatedAt(history.getUpdatedAt())
                .build();
    }

    public HealthReportResponse mapHealthReport(ReportEntity report) {
        AnimalEntity animal = report.getAnimal();
        UserEntity farmer = animal != null ? animal.getFarmer() : null;

        return HealthReportResponse.builder()
                .id(report.getId())
                .animalId(animal != null ? animal.getId() : null)
                .animalName(animal != null ? animal.getAnimalName() : null)
                .tagNumber(animal != null ? animal.getTagNumber() : null)
                .farmerId(farmer != null ? farmer.getId() : null)
                .farmerName(farmer != null ? farmer.getFullName() : null)
                .doctorName(report.getDoctorName())
                .diagnosis(report.getDiagnosis())
                .treatment(report.getTreatment())
                .remarks(report.getRemarks())
                .reportDate(report.getReportDate())
                .createdAt(report.getCreatedAt())
                .updatedAt(report.getUpdatedAt())
                .build();
    }

    public DoctorProfileResponse mapDoctorProfile(
            DoctorProfileEntity profile) {

        UserEntity doctor = profile.getDoctor();

        return DoctorProfileResponse.builder()
                .id(profile.getId())
                .doctorId(doctor != null ? doctor.getId() : null)
                .userId(doctor != null && doctor.getUserId() != null
                        ? doctor.getUserId().toString()
                        : null)
                .fullName(doctor != null ? doctor.getFullName() : null)
                .mobile(doctor != null ? doctor.getMobile() : null)
                .email(doctor != null ? doctor.getEmail() : null)
                .village(doctor != null ? doctor.getVillage() : null)
                .state(doctor != null ? doctor.getState() : null)
                .pincode(doctor != null ? doctor.getPincode() : null)
                .photoUrl(profile.getPhotoUrl())
                .degree(profile.getDegree())
                .specialization(profile.getSpecialization())
                .clinicName(profile.getClinicName())
                .clinicAddress(profile.getClinicAddress())
                .clinicContact(profile.getClinicContact())
                .experience(profile.getExperience())
                .registrationNumber(profile.getRegistrationNumber())
                .about(profile.getAbout())
                .available(profile.getAvailable())
                .build();
    }
}