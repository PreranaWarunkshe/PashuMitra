package com.pashumitra.service.impl;

import com.pashumitra.dto.*;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.AppointmentEntity;
import com.pashumitra.entity.AppointmentStatus;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.AnimalRepository;
import com.pashumitra.repository.AppointmentRepository;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.FarmerDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FarmerDashboardServiceImpl implements FarmerDashboardService {

    private final AnimalRepository animalRepository;
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    //  Dashboard

    @Override
    public FarmerDashboardResponse getDashboard(String userId) {

        try {

            UserEntity farmer = userRepository.findByKeycloakId(userId)
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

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

            UserEntity farmer = userRepository.findByKeycloakId(userId)
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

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
                    .color(request.getColor())
                    .tagNumber(request.getTagNumber())
                    .healthStatus(request.getHealthStatus())
                    .photoUrl(request.getPhotoUrl())
                    .farmer(farmer)
                    .build();

            AnimalEntity savedAnimal = animalRepository.save(animal);

            return AnimalResponse.builder()
                    .id(savedAnimal.getId())
                    .animalName(savedAnimal.getAnimalName())
                    .animalType(savedAnimal.getAnimalType())
                    .breed(savedAnimal.getBreed())
                    .age(savedAnimal.getAge())
                    .gender(savedAnimal.getGender())
                    .weight(savedAnimal.getWeight())
                    .color(savedAnimal.getColor())
                    .tagNumber(savedAnimal.getTagNumber())
                    .healthStatus(savedAnimal.getHealthStatus())
                    .photoUrl(savedAnimal.getPhotoUrl())
                    .farmerId(farmer.getId())
                    .farmerName(farmer.getFullName())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    //  Get All Animals

    @Override
    public List<AnimalResponse> getAllAnimals(String userId) {

        try {

            UserEntity farmer = userRepository.findByKeycloakId(userId)
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

            List<AnimalEntity> animals = animalRepository.findByFarmer(farmer);

            return animals.stream().map(animal ->
                    AnimalResponse.builder()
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
                            .farmerId(farmer.getId())
                            .farmerName(farmer.getFullName())
                            .build()
            ).collect(Collectors.toList());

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
            animal.setColor(request.getColor());
            animal.setTagNumber(request.getTagNumber());
            animal.setHealthStatus(request.getHealthStatus());
            animal.setPhotoUrl(request.getPhotoUrl());

            AnimalEntity updatedAnimal = animalRepository.save(animal);

            return AnimalResponse.builder()
                    .id(updatedAnimal.getId())
                    .animalName(updatedAnimal.getAnimalName())
                    .animalType(updatedAnimal.getAnimalType())
                    .breed(updatedAnimal.getBreed())
                    .age(updatedAnimal.getAge())
                    .gender(updatedAnimal.getGender())
                    .weight(updatedAnimal.getWeight())
                    .color(updatedAnimal.getColor())
                    .tagNumber(updatedAnimal.getTagNumber())
                    .healthStatus(updatedAnimal.getHealthStatus())
                    .photoUrl(updatedAnimal.getPhotoUrl())
                    .farmerId(updatedAnimal.getFarmer().getId())
                    .farmerName(updatedAnimal.getFarmer().getFullName())
                    .build();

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

            animalRepository.delete(animal);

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

            UserEntity farmer = userRepository.findByKeycloakId(userId)
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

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

            return AppointmentResponse.builder()
                    .id(savedAppointment.getId())

                    .farmerId(farmer.getId())
                    .farmerName(farmer.getFullName())

                    .doctorId(doctor.getId())
                    .doctorName(doctor.getFullName())

                    .animalId(animal.getId())
                    .animalName(animal.getAnimalName())

                    .appointmentDate(savedAppointment.getAppointmentDate())
                    .appointmentTime(savedAppointment.getAppointmentTime())
                    .reason(savedAppointment.getReason())
                    .description(savedAppointment.getDescription())
                    .status(savedAppointment.getStatus())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
//  Get All Appointments

    @Override
    public List<AppointmentResponse> getAllAppointments(String userId) {

        try {

            UserEntity farmer = userRepository.findByKeycloakId(userId)
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));

            List<AppointmentEntity> appointments =
                    appointmentRepository.findByFarmer(farmer);

            return appointments.stream().map(appointment ->

                    AppointmentResponse.builder()
                            .id(appointment.getId())

                            .farmerId(farmer.getId())
                            .farmerName(farmer.getFullName())

                            .doctorId(appointment.getDoctor().getId())
                            .doctorName(appointment.getDoctor().getFullName())

                            .animalId(appointment.getAnimal().getId())
                            .animalName(appointment.getAnimal().getAnimalName())

                            .appointmentDate(appointment.getAppointmentDate())
                            .appointmentTime(appointment.getAppointmentTime())
                            .reason(appointment.getReason())
                            .description(appointment.getDescription())
                            .status(appointment.getStatus())
                            .build()

            ).toList();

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

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

//  Update Appointment

    @Override
    public AppointmentResponse updateAppointment(Long appointmentId,
                                                 AppointmentRequest request) {

        try {

            AppointmentEntity appointment = appointmentRepository.findById(appointmentId)
                    .orElseThrow(() -> new RuntimeException("Appointment not found"));

            UserEntity doctor = userRepository.findByIdAndDeletedFalse(request.getDoctorId())
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));

            AnimalEntity animal = animalRepository.findById(request.getAnimalId())
                    .orElseThrow(() -> new RuntimeException("Animal not found"));

            appointment.setDoctor(doctor);
            appointment.setAnimal(animal);
            appointment.setAppointmentDate(request.getAppointmentDate());
            appointment.setAppointmentTime(request.getAppointmentTime());
            appointment.setReason(request.getReason());
            appointment.setDescription(request.getDescription());

            AppointmentEntity updatedAppointment =
                    appointmentRepository.save(appointment);

            return AppointmentResponse.builder()
                    .id(updatedAppointment.getId())

                    .farmerId(updatedAppointment.getFarmer().getId())
                    .farmerName(updatedAppointment.getFarmer().getFullName())

                    .doctorId(updatedAppointment.getDoctor().getId())
                    .doctorName(updatedAppointment.getDoctor().getFullName())

                    .animalId(updatedAppointment.getAnimal().getId())
                    .animalName(updatedAppointment.getAnimal().getAnimalName())

                    .appointmentDate(updatedAppointment.getAppointmentDate())
                    .appointmentTime(updatedAppointment.getAppointmentTime())
                    .reason(updatedAppointment.getReason())
                    .description(updatedAppointment.getDescription())
                    .status(updatedAppointment.getStatus())
                    .build();

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

//  Cancel Appointment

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
}