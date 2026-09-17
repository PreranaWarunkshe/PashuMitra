package com.pashumitra.service.impl;

import com.pashumitra.dto.*;
import com.pashumitra.entity.*;
import com.pashumitra.mapper.FarmerDashboardMapper;
import com.pashumitra.repository.*;
import com.pashumitra.service.FarmerDashboardService;
import com.pashumitra.service.NotificationService;
import com.pashumitra.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class FarmerDashboardServiceImpl implements FarmerDashboardService {

    private final AnimalRepository animalRepository;
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final VaccinationRepository vaccinationRepository;
    private final HealthHistoryRepository healthHistoryRepository;
    private final ReportRepository reportRepository;
    private final NotificationRepository notificationRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final FarmerDashboardMapper mapper;
    private final NotificationService notificationService;

    //  Dashboard

    @Override
    public FarmerDashboardResponse getDashboard(String userId) {

        try {

            UserEntity farmer = userService.findByEmail(userId);
            Long totalAnimals = animalRepository.countByFarmer(farmer);

            return FarmerDashboardResponse.builder()
                    .farmerId(farmer.getId())
                    .farmerName(farmer.getFullName())
                    .village(farmer.getVillage())
                    .state(farmer.getState())
                    .totalAnimals(totalAnimals)
                    .build();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    //  Add Animal

    @Override
    public AnimalResponse addAnimal(String userId, AnimalRequest request) {

        try {

            UserEntity farmer = userService.findByEmail(userId);
            if (animalRepository.existsByTagNumber(request.getTagNumber())) {
                throw new RuntimeException("Animal Tag Number already exists");
            }

            AnimalEntity animal = AnimalEntity.builder()
                    .animalName(request.getAnimalName())
                    .animalType(request.getAnimalType())
                    .breed(request.getBreed())
                    .age(request.getAge())
                    .gender(request.getGender())
                    .weight(request.getWeight())
                    .tagNumber(request.getTagNumber())
                    .healthStatus(request.getHealthStatus())
                    .vaccinated(request.getVaccinated())
                    .vaccinationDate(request.getVaccinationDate())
                    .photoUrl(request.getPhotoUrl())
                    .farmer(farmer)
                    .build();

            AnimalEntity savedAnimal = animalRepository.save(animal);

            return mapper.toAnimalResponse(savedAnimal);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    //  Get All Animals

    @Override
    public List<AnimalResponse> getAllAnimals(String userId) {

        try {
            UserEntity farmer = userService.findByEmail(userId);

//            UserEntity farmer = userRepository
//                    .findByIdAndDeletedFalse(Long.parseLong(userId))
//                    .orElseThrow(() -> new RuntimeException("Farmer not found"));
            List<AnimalEntity> animals = animalRepository.findByFarmer(farmer);

            return animals.stream()
                    .filter(animal -> !Boolean.TRUE.equals(animal.getDeleted()))
                    .map(mapper::toAnimalResponse)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    //  Get Animal By Id

    @Override
    public AnimalResponse getAnimalById(Long animalId) {

        try {

            AnimalEntity animal = animalRepository.findById(animalId)
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            return mapper.toAnimalResponse(animal);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

//  Update Animal

    @Override
    public AnimalResponse updateAnimal(Long animalId, AnimalRequest request) {

        try {

            AnimalEntity animal = animalRepository.findById(animalId)
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            if (!animal.getTagNumber().equals(request.getTagNumber())
                    && animalRepository.existsByTagNumber(request.getTagNumber())) {
                throw new RuntimeException("Tag Number already exists");
            }

            animal.setAnimalName(request.getAnimalName());
            animal.setAnimalType(request.getAnimalType());
            animal.setBreed(request.getBreed());
            animal.setAge(request.getAge());
            animal.setGender(request.getGender());
            animal.setWeight(request.getWeight());
            animal.setTagNumber(request.getTagNumber());
            animal.setHealthStatus(request.getHealthStatus());
            animal.setPhotoUrl(request.getPhotoUrl());

            AnimalEntity updatedAnimal = animalRepository.save(animal);


            return mapper.toAnimalResponse( updatedAnimal);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

//  Delete Animal
    @Override
    public ApiResponse deleteAnimal(Long animalId) {

        try {

            AnimalEntity animal = animalRepository.findById(animalId)
                    .orElseThrow(() -> new RuntimeException("Animal not found"));
            animal.setDeleted(true);
            animalRepository.save(animal);

            return ApiResponse.builder()
                    .success(true)
                    .message("Animal deleted successfully")
                    .build();

        } catch (Exception e) {

            return ApiResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .build();
        }
    }


//  Book Appointment

    @Override
    public AppointmentResponse bookAppointment(String userId,
                                               AppointmentRequest request) {

        try {

            UserEntity farmer = userService.findByEmail(userId);
            UserEntity doctor = userRepository
                    .findByIdAndDeletedFalse(request.getDoctorId())
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));

            AnimalEntity animal = animalRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            AppointmentEntity appointment = AppointmentEntity.builder()
                    .farmer(farmer)
                    .doctor(doctor)
                    .animal(animal)
                    .appointmentDate(request.getAppointmentDate())
                    .appointmentTime(request.getAppointmentTime())
                    .reason(request.getReason())
                    .description(request.getDescription())
                    .status(AppointmentStatus.PENDING)
                    .build();

            AppointmentEntity savedAppointment =
                    appointmentRepository.save(appointment);
            notificationService.createNotification(
                    doctor.getId(),
                    "New Appointment",
                    "Farmer " + farmer.getFullName()
                            + " has booked a new appointment."
            );

            return mapper.toAppointmentResponse( savedAppointment);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
//  Get All Appointments

    @Override
    public List<AppointmentResponse> getAllAppointments(String userId) {

        try {

            UserEntity farmer = userService.findByEmail(userId);
//            UserEntity farmer = userRepository
//                    .findByIdAndDeletedFalse(Long.parseLong(userId))
//                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

            List<AppointmentEntity> appointments =
                    appointmentRepository.findByFarmer(farmer);

            return appointments.stream()
                    .map(mapper::toAppointmentResponse) .toList();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
//  Get Appointment By Id
    @Override
    public AppointmentResponse getAppointmentById(Long appointmentId) {

        try {

            AppointmentEntity appointment = appointmentRepository.findById(appointmentId)
                    .orElseThrow(() -> new RuntimeException("Appointment not found"));

            return mapper.toAppointmentResponse( appointment);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

//  Update Appointment

    @Override
    public AppointmentResponse updateAppointment(
            Long appointmentId,
            AppointmentRequest request) {
        try {
            AppointmentEntity appointment = appointmentRepository
                    .findById(appointmentId)
                    .orElseThrow(() ->
                            new RuntimeException("Appointment not found"));
            UserEntity farmer = appointment.getFarmer();
            AnimalEntity animal = animalRepository
                    .findById(request.getAnimalId())
                    .orElseThrow(() ->
                            new RuntimeException("Animal not found"));

            // Update appointment
            appointment.setAnimal(animal);
            appointment.setAppointmentDate(request.getAppointmentDate());
            appointment.setAppointmentTime(request.getAppointmentTime());
            appointment.setReason(request.getReason());
            appointment.setDescription(request.getDescription());

            AppointmentEntity updatedAppointment =
                    appointmentRepository.save(appointment);

            return mapper.toAppointmentResponse( updatedAppointment);

        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());
        }
    }//  Cancel Appointment

    @Override
    public ApiResponse cancelAppointment(Long appointmentId) {

        try {

            AppointmentEntity appointment = appointmentRepository.findById(appointmentId)
                    .orElseThrow(() -> new RuntimeException("Appointment not found"));

            appointment.setStatus(AppointmentStatus.CANCELLED);

            appointmentRepository.save(appointment);

            return ApiResponse.builder()
                    .success(true)
                    .message("Appointment cancelled successfully")
                    .build();

        } catch (Exception e) {

            return ApiResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .build();
        }
    }
    // ================= Add Vaccination =================

    @Override
    public VaccinationResponse addVaccination(String userId,
                                              VaccinationRequest request) {

        try {
            UserEntity farmer = userService.findByEmail(userId);
            AnimalEntity animal = animalRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            VaccinationEntity vaccination = VaccinationEntity.builder()
                    .farmer(farmer)
                    .animal(animal)
                    .vaccineName(request.getVaccineName())
                    .vaccinationDate(request.getVaccinationDate())
                    .nextDueDate(request.getNextDueDate())
                    .veterinarianName(request.getVeterinarianName())
                    .remarks(request.getRemarks())
                    .build();

            VaccinationEntity savedVaccination = vaccinationRepository.save(vaccination);

            return mapper.toVaccinationResponse( savedVaccination);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

// ================= Get All Vaccinations =================

    @Override
    public List<VaccinationResponse> getAllVaccinations(String userId) {

        try {

            UserEntity farmer = userService.findByEmail(userId);

            List<VaccinationEntity> vaccinations =
                    vaccinationRepository.findByFarmer(farmer);

            return vaccinations.stream()
                    .filter(vaccination ->
                    !Boolean.TRUE.equals( vaccination.getDeleted()))
                    .map(mapper::toVaccinationResponse) .toList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

// Get Vaccination By Id

    @Override
    public VaccinationResponse getVaccinationById(Long vaccinationId) {

        try {

            VaccinationEntity vaccination = vaccinationRepository.findById(vaccinationId)
                    .orElseThrow(() -> new RuntimeException("Vaccination not found"));

            return mapper.toVaccinationResponse( vaccination);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
    // ================= Update Vaccination =================

    @Override
    public VaccinationResponse updateVaccination(Long vaccinationId,
                                                 VaccinationRequest request) {

        try {

            VaccinationEntity vaccination = vaccinationRepository.findById(vaccinationId)
                    .orElseThrow(() -> new RuntimeException("Vaccination not found"));

            AnimalEntity animal = animalRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            vaccination.setAnimal(animal);
            vaccination.setVaccineName(request.getVaccineName());
            vaccination.setVaccinationDate(request.getVaccinationDate());
            vaccination.setNextDueDate(request.getNextDueDate());
            vaccination.setVeterinarianName(request.getVeterinarianName());
            vaccination.setRemarks(request.getRemarks());

            VaccinationEntity updatedVaccination =
                    vaccinationRepository.save(vaccination);
            return mapper.toVaccinationResponse( updatedVaccination);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

// Delete Vaccination

    @Override
    public ApiResponse deleteVaccination(Long vaccinationId) {
        try {
            VaccinationEntity vaccination = vaccinationRepository.findById(vaccinationId)
                    .orElseThrow(() -> new RuntimeException("Vaccination not found"));
            vaccination.setDeleted(true);
            vaccinationRepository.save(vaccination);

            return ApiResponse.builder()
                    .success(true)
                    .message("Vaccination deleted successfully")
                    .build();
        } catch (Exception e) {
            return ApiResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .build();
        }
    }

    //  Add Health Record

    @Override
    public HealthHistoryResponse addHealthRecord(
            String userId,
            HealthHistoryRequest request) {

        try {
            UserEntity farmer = userService.findByEmail(userId);
            AnimalEntity animal = animalRepository.findById(request.getAnimalId())
                    .orElseThrow(() ->
                            new RuntimeException("Animal not found"));
            if (!animal.getFarmer().getId().equals(farmer.getId())) {
                throw new RuntimeException(
                        "You are not authorized to add health record for this animal"
                );
            }
            HealthHistoryEntity healthHistory =
                    HealthHistoryEntity.builder()
                            .animal(animal)
                            .disease(request.getDisease())
                            .symptoms(request.getSymptoms())
                            .diagnosis(request.getDiagnosis())
                            .treatment(request.getTreatment())
                            .medicine(request.getMedicine())
                            .doctorName(request.getDoctorName())
                            .visitDate(request.getVisitDate())
                            .nextVisitDate(request.getNextVisitDate())
                            .remarks(request.getRemarks())
                            .build();
            HealthHistoryEntity savedRecord =
                    healthHistoryRepository.save(healthHistory);
            return mapper.toHealthHistoryResponse(savedRecord);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
// ================= Get All Health Records =================

    @Override
    public List<HealthHistoryResponse> getAllHealthRecords(String userId) {
        try {
            UserEntity farmer = userService.findByEmail(userId);
            List<HealthHistoryEntity> healthRecords =
                    healthHistoryRepository.findByAnimalFarmer(farmer);

            return healthRecords.stream()
                    .filter(record -> !Boolean.TRUE.equals( record.getDeleted()))
                    .map(mapper::toHealthHistoryResponse)
                    .toList();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    // ================= Get Health Record By Id =================

    @Override
    public HealthHistoryResponse getHealthRecordById(Long healthRecordId) {

        try {

            HealthHistoryEntity record = healthHistoryRepository.findById(healthRecordId)
                    .orElseThrow(() -> new RuntimeException("Health record not found"));
            return mapper.toHealthHistoryResponse( record);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

// Update Health Record

    @Override
    public HealthHistoryResponse updateHealthRecord(Long healthRecordId,
                                                    HealthHistoryRequest request) {

        try {

            HealthHistoryEntity record = healthHistoryRepository.findById(healthRecordId)
                    .orElseThrow(() -> new RuntimeException("Health record not found"));

            AnimalEntity animal = animalRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            record.setAnimal(animal);
            record.setDisease(request.getDisease());
            record.setSymptoms(request.getSymptoms());
            record.setDiagnosis(request.getDiagnosis());
            record.setTreatment(request.getTreatment());
            record.setMedicine(request.getMedicine());
            record.setDoctorName(request.getDoctorName());
            record.setVisitDate(request.getVisitDate());
            record.setNextVisitDate(request.getNextVisitDate());
            record.setRemarks(request.getRemarks());

            HealthHistoryEntity updatedRecord = healthHistoryRepository.save(record);
            return mapper.toHealthHistoryResponse( updatedRecord);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
// Delete Health Record

    @Override
    public ApiResponse deleteHealthRecord(Long healthRecordId) {

        try {

            HealthHistoryEntity record = healthHistoryRepository.findById(healthRecordId)
                    .orElseThrow(() -> new RuntimeException("Health record not found"));
            record.setDeleted(true);
            healthHistoryRepository.save(record);
            return ApiResponse.builder()
                    .success(true)
                    .message("Health record deleted successfully")
                    .build();
        } catch (Exception e) {
            return ApiResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .build();
        }
    }

    @Override
    public List<ReportResponse> getReports(String userId) {

        try {

            UserEntity farmer = userService.findByEmail(userId);
            List<ReportEntity> reports =
                    reportRepository.findByAnimalFarmer(farmer);

            return reports.stream()
                    .filter(report -> report.getAnimal() != null &&
                            !Boolean.TRUE.equals( report.getAnimal() .getDeleted()))
                    .map(mapper::toReportResponse)
                    .toList();
        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());

        }
    }
// Get Report By Id

    @Override
    public ReportResponse getReportById(Long reportId) {

        try {

            ReportEntity report =
                    reportRepository.findById(reportId)
                            .orElseThrow(() ->
                                    new RuntimeException("Report not found"));
            return mapper.toReportResponse(report);

        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());

        }
    }
//    @Override
//    public List<NotificationResponse> getNotifications(String userId) {
//
//        try {
//            UserEntity farmer = userService.findByEmail(userId);
////            UserEntity farmer = userRepository
////                    .findByIdAndDeletedFalse(Long.parseLong(userId))
////                    .orElseThrow(() -> new RuntimeException("Farmer not found"));
//            List<NotificationEntity> notifications =
//                    notificationRepository.findByUser(farmer);
//            return notifications.stream()
//                    .filter(notification -> !Boolean.TRUE.equals( notification.getDeleted()))
//                    .map(mapper::toNotificationResponse)
//                    .toList();
//
////            return notifications.stream()
////                    .map(notification ->
////
////                            NotificationResponse.builder()
////                                    .id(notification.getId())
////                                    .title(notification.getTitle())
////                                    .message(notification.getMessage())
////                                    .isRead(notification.isRead())
////                                    .createdAt(notification.getCreatedAt())
////                                    .build()
////
////                    ).toList();
//
//        } catch (Exception e) {
//            throw new RuntimeException(e.getMessage());
//        }
//    }
//// Mark Notification As Read
//
//    @Override
//    public ApiResponse markNotificationAsRead(Long notificationId) {
//
//        try {
//
//            NotificationEntity notification = notificationRepository.findById(notificationId)
//                    .orElseThrow(() -> new RuntimeException("Notification not found"));
//
//            notification.setRead(true);
//
//            notificationRepository.save(notification);
//
//            return ApiResponse.builder()
//                    .success(true)
//                    .message("Notification marked as read successfully")
//                    .build();
//
//        } catch (Exception e) {
//
//            return ApiResponse.builder()
//                    .success(false)
//                    .message(e.getMessage())
//                    .build();
//        }
//    }
//
//
//// Delete Notification
//
//    @Override
//    public ApiResponse deleteNotification(Long notificationId) {
//
//        try {
//
//            NotificationEntity notification = notificationRepository.findById(notificationId)
//                    .orElseThrow(() -> new RuntimeException("Notification not found"));
//
//            notification.setDeleted(true);
//            notificationRepository.save(notification);
//
//            return ApiResponse.builder()
//                    .success(true)
//                    .message("Notification deleted successfully")
//                    .build();
//
//        } catch (Exception e) {
//
//            return ApiResponse.builder()
//                    .success(false)
//                    .message(e.getMessage())
//                    .build();
//        }
//    }
    //  Get Profile

    @Override
    public ProfileResponse getProfile(String userId) {

        try {
//            UserEntity farmer = userRepository
//                    .findByIdAndDeletedFalse(Long.parseLong(userId))
//                    .orElseThrow(() -> new RuntimeException("Farmer not found"));
            UserEntity farmer = userRepository
                    .findByEmail(userId)
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

            return mapper.toProfileResponse(farmer);

        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());

        }
    }


//  Update Profile

    @Override
    public ProfileResponse updateProfile(String userId,
                                         ProfileRequest request) {

        try {

//            UserEntity farmer = userRepository
//                    .findByIdAndDeletedFalse(Long.parseLong(userId))
//                    .orElseThrow(() -> new RuntimeException("Farmer not found"));
            UserEntity farmer = userService.findByEmail(userId);
            farmer.setFullName(request.getFullName());
            farmer.setEmail(request.getEmail());
            farmer.setMobile(request.getMobile());
            farmer.setVillage(request.getVillage());
            farmer.setState(request.getState());
            farmer.setPincode(request.getPincode());

            UserEntity updatedUser = userRepository.save(farmer);

            return mapper.toProfileResponse( updatedUser);

        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());

        }
    }


// ================= Change Password =================

    @Override
    public ApiResponse changePassword(String userId,
                                      ChangePasswordRequest request) {

        try {

            UserEntity farmer = userService.findByEmail(userId);
//
//            UserEntity farmer = userRepository
//                    .findByIdAndDeletedFalse(Long.parseLong(userId))
//                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

            // Current password check
            if (!passwordEncoder.matches(request.getCurrentPassword(), farmer.getPassword())) {

                return ApiResponse.builder()
                        .success(false)
                        .message("Current password is incorrect")
                        .build();
            }

            // New password & Confirm password check
            if (!request.getNewPassword().equals(request.getConfirmPassword())) {

                return ApiResponse.builder()
                        .success(false)
                        .message("New password and Confirm password do not match")
                        .build();
            }

            // Encode new password
            farmer.setPassword(passwordEncoder.encode(request.getNewPassword()));

            userRepository.save(farmer);

            return ApiResponse.builder()
                    .success(true)
                    .message("Password changed successfully")
                    .build();

        } catch (Exception e) {

            return ApiResponse.builder()
                    .success(false)
                    .message(e.getMessage())
                    .build();
        }
    }
}