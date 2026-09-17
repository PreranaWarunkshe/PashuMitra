package com.pashumitra.service.impl;

import com.pashumitra.dto.AnimalResponse;
import com.pashumitra.dto.AppointmentResponse;
import com.pashumitra.dto.DoctorDashboardResponse;
import com.pashumitra.dto.DoctorProfileRequest;
import com.pashumitra.dto.DoctorProfileResponse;
import com.pashumitra.dto.HealthHistoryResponse;
import com.pashumitra.dto.HealthReportResponse;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.AppointmentEntity;
import com.pashumitra.entity.AppointmentStatus;
import com.pashumitra.entity.DoctorProfileEntity;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.mapper.DoctorDashboardMapper;
import com.pashumitra.repository.AnimalRepository;
import com.pashumitra.repository.AppointmentRepository;
import com.pashumitra.repository.DoctorProfileRepository;
import com.pashumitra.repository.HealthHistoryRepository;
import com.pashumitra.repository.ReportRepository;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.DoctorDashboardService;
import com.pashumitra.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorDashboardServiceImpl implements DoctorDashboardService {

    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final AnimalRepository animalRepository;
    private final HealthHistoryRepository healthHistoryRepository;
    private final ReportRepository reportRepository;
    private final DoctorProfileRepository doctorProfileRepository;
    private final DoctorDashboardMapper doctorDashboardMapper;
    private final NotificationService notificationService;

    private UserEntity getCurrentDoctor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {
            throw new RuntimeException("Doctor is not authenticated");
        }

        String username = authentication.getName();

        UserEntity doctor = userRepository.findByEmail(username)
                .orElseGet(() -> userRepository.findByMobile(username)
                        .orElseThrow(() -> new RuntimeException("Doctor not found")));

        if (doctor.getRole() == null ||
                !doctor.getRole().name().equalsIgnoreCase("DOCTOR")) {
            throw new RuntimeException("Access denied. User is not a doctor");
        }

        if (!doctor.isActive() || doctor.isDeleted()) {
            throw new RuntimeException("Doctor account is inactive");
        }

        return doctor;
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorDashboardResponse getDashboard() {
        UserEntity doctor = getCurrentDoctor();
        LocalDate today = LocalDate.now();

        List<AppointmentEntity> appointments = appointmentRepository.findByDoctor(doctor);

        long todayAppointments = appointments.stream()
                .filter(a -> today.equals(a.getAppointmentDate()))
                .count();

        long pendingAppointments = appointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.PENDING)
                .count();

        long completedAppointments = appointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.COMPLETED)
                .count();

        long totalPatients = appointments.stream()
                .map(AppointmentEntity::getFarmer)
                .filter(Objects::nonNull)
                .map(UserEntity::getId)
                .filter(Objects::nonNull)
                .distinct()
                .count();

        List<AppointmentResponse> upcomingAppointments = appointments.stream()
                .filter(a -> a.getAppointmentDate() != null &&
                        !a.getAppointmentDate().isBefore(today))
                .sorted(Comparator
                        .comparing(AppointmentEntity::getAppointmentDate)
                        .thenComparing(AppointmentEntity::getAppointmentTime))
                .limit(5)
                .map(doctorDashboardMapper::mapAppointment)
                .toList();

        return DoctorDashboardResponse.builder()
                .doctorName(doctor.getFullName())
                .todayAppointments(todayAppointments)
                .pendingAppointments(pendingAppointments)
                .completedAppointments(completedAppointments)
                .totalPatients(totalPatients)
                .upcomingAppointments(upcomingAppointments)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentResponse> getAppointments() {
        UserEntity doctor = getCurrentDoctor();

        return appointmentRepository.findByDoctor(doctor)
                .stream()
                .map(doctorDashboardMapper::mapAppointment)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentResponse getAppointmentById(Long id) {
        UserEntity doctor = getCurrentDoctor();

        AppointmentEntity appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        verifyDoctorAppointment(appointment, doctor);

        return doctorDashboardMapper.mapAppointment(appointment);
    }
    @Override
    public AppointmentResponse acceptAppointment(Long id) {

        UserEntity doctor = getCurrentDoctor();

        AppointmentEntity appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found"));

        verifyDoctorAppointment(appointment, doctor);

        if (appointment.getStatus() != AppointmentStatus.PENDING) {
            throw new RuntimeException(
                    "Only pending appointments can be accepted");
        }

        appointment.setStatus(AppointmentStatus.ACCEPTED);

        AppointmentEntity savedAppointment = appointmentRepository.save(appointment);

        // Notify Farmer
        notificationService.createNotification(
                appointment.getFarmer().getId(),
                "Appointment Accepted",
                "Dr. " + doctor.getFullName()
                        + " has accepted your appointment for "
                        + appointment.getAppointmentDate()
                        + " at "
                        + appointment.getAppointmentTime()
        );

        return doctorDashboardMapper.mapAppointment(savedAppointment);
    }
    @Override
    public AppointmentResponse rejectAppointment(Long id) {

        UserEntity doctor = getCurrentDoctor();

        AppointmentEntity appointment = appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found"));
        verifyDoctorAppointment(appointment, doctor);

        if (appointment.getStatus() != AppointmentStatus.PENDING) {
            throw new RuntimeException(
                    "Only pending appointments can be rejected");
        }

        appointment.setStatus(AppointmentStatus.REJECTED);

        AppointmentEntity savedAppointment =
                appointmentRepository.save(appointment);

        // Notify Farmer
        notificationService.createNotification(appointment.getFarmer().getId(), "Appointment Rejected",
                "Dr. " + doctor.getFullName() + " has rejected your appointment for " + appointment.getAppointmentDate()
                        + " at " + appointment.getAppointmentTime()
        );

        return doctorDashboardMapper.mapAppointment(savedAppointment);
    }

    @Override
    public AppointmentResponse completeAppointment(Long id) {
        UserEntity doctor = getCurrentDoctor();

        AppointmentEntity appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        verifyDoctorAppointment(appointment, doctor);

        if (appointment.getStatus() != AppointmentStatus.ACCEPTED) {
            throw new RuntimeException(
                    "Only accepted appointments can be completed");
        }
        appointment.setStatus(AppointmentStatus.COMPLETED);

        return doctorDashboardMapper.mapAppointment(
                appointmentRepository.save(appointment));
    }

    @Override
    @Transactional(readOnly = true)
    public AnimalResponse getAnimalDetails(Long animalId) {
        UserEntity doctor = getCurrentDoctor();

        AnimalEntity animal = animalRepository.findById(animalId)
                .orElseThrow(() -> new RuntimeException("Animal not found"));

        verifyDoctorHasAnimal(doctor, animalId);

        return doctorDashboardMapper.mapAnimal(animal);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HealthHistoryResponse> getHealthHistory(Long animalId) {
        UserEntity doctor = getCurrentDoctor();

        verifyDoctorHasAnimal(doctor, animalId);

        AnimalEntity animal = animalRepository.findById(animalId)
                .orElseThrow(() -> new RuntimeException("Animal not found"));

        return healthHistoryRepository.findByAnimal(animal)
                .stream()
                .filter(history ->
                        !Boolean.TRUE.equals(history.getDeleted()))
                .map(doctorDashboardMapper::mapHealthHistory)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HealthReportResponse> getHealthReports() {
        UserEntity doctor = getCurrentDoctor();

        Set<Long> doctorAnimalIds = appointmentRepository.findByDoctor(doctor)
                .stream()
                .map(AppointmentEntity::getAnimal)
                .filter(Objects::nonNull)
                .map(AnimalEntity::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        if (doctorAnimalIds.isEmpty()) {
            return Collections.emptyList();
        }
        return reportRepository.findAll()
                .stream()
                .filter(report -> report.getAnimal() != null && report.getAnimal().getId() != null &&
                                doctorAnimalIds.contains(report.getAnimal().getId()))
                .map(doctorDashboardMapper::mapHealthReport)
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public DoctorProfileResponse getProfile() {
        UserEntity doctor = getCurrentDoctor();

        DoctorProfileEntity profile = doctorProfileRepository.findByDoctor(doctor)
                .orElseThrow(() ->
                        new RuntimeException("Doctor profile not found"));

        return doctorDashboardMapper.mapDoctorProfile(profile);
    }
    @Override
    public DoctorProfileResponse updateProfile(DoctorProfileRequest request) {
        if (request == null) {
            throw new RuntimeException(
                    "Doctor profile request cannot be null");
        }
        UserEntity doctor = getCurrentDoctor();
        DoctorProfileEntity profile = doctorProfileRepository.findByDoctor(doctor)
                .orElseGet(() -> DoctorProfileEntity.builder()
                        .doctor(doctor)
                        .build());

        if (request.getPhotoUrl() != null) {
            profile.setPhotoUrl(request.getPhotoUrl());
        }
        if (request.getDegree() != null) {
            profile.setDegree(request.getDegree());
        }
        if (request.getSpecialization() != null) {
            profile.setSpecialization(request.getSpecialization());
        }
        if (request.getClinicName() != null) {
            profile.setClinicName(request.getClinicName());
        }
        if (request.getClinicAddress() != null) {
            profile.setClinicAddress(request.getClinicAddress());
        }
        if (request.getClinicContact() != null) {
            profile.setClinicContact(request.getClinicContact());
        }
        if (request.getExperience() != null) {
            profile.setExperience(request.getExperience());
        }
        if (request.getRegistrationNumber() != null) {
            profile.setRegistrationNumber(request.getRegistrationNumber());
        }
        if (request.getAbout() != null) {
            profile.setAbout(request.getAbout());
        }
        if (request.getAvailable() != null) {
            profile.setAvailable(request.getAvailable());
        }
        DoctorProfileEntity saved = doctorProfileRepository.save(profile);

        return doctorDashboardMapper.mapDoctorProfile(saved);
    }
    private void verifyDoctorAppointment(
            AppointmentEntity appointment,
            UserEntity doctor) {

        if (appointment.getDoctor() == null || !Objects.equals(appointment.getDoctor().getId(), doctor.getId())) {

            throw new RuntimeException(
                    "You are not authorized to access this appointment");
        }
    }
    private void verifyDoctorHasAnimal(
            UserEntity doctor,
            Long animalId) {

        boolean exists = appointmentRepository.findByDoctor(doctor)
                .stream()
                .anyMatch(a ->
                        a.getAnimal() != null && Objects.equals(a.getAnimal().getId(), animalId));

        if (!exists) {
            throw new RuntimeException(
                    "You are not authorized to access this animal");
        }
    }
}