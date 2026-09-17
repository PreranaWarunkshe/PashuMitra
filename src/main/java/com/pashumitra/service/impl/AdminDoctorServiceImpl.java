package com.pashumitra.service.impl;
import com.pashumitra.dto.DoctorDetailsResponse;
import com.pashumitra.dto.DoctorListResponse;
import com.pashumitra.dto.UpdateDoctorRequest;
import com.pashumitra.dto.UpdateDoctorStatusRequest;
import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.AdminDoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminDoctorServiceImpl implements AdminDoctorService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DoctorListResponse> getAllDoctors() {

        return userRepository
                .findByDeletedFalse()
                .stream()
                .filter(user -> user.getRole() == Role.DOCTOR)
                .map(this::mapToListResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorDetailsResponse getDoctorById(Long id) {

        UserEntity doctor = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        if (doctor.getRole() != Role.DOCTOR) {
            throw new RuntimeException("User is not a doctor");
        }

        return mapToDetailsResponse(doctor);
    }

    @Override
    @Transactional
    public DoctorDetailsResponse updateDoctor(Long id, UpdateDoctorRequest request) {
        UserEntity doctor = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        if (doctor.getRole() != Role.DOCTOR) {
            throw new RuntimeException("User is not a doctor");
        }

        // Check email belongs to another user
        userRepository.findByEmail(request.getEmail())
                .ifPresent(existingUser -> {
                    if (!existingUser.getId().equals(id)) {
                        throw new RuntimeException("Email already exists");
                    }
                });

        // Check mobile belongs to another user
        userRepository.findByMobile(request.getMobile())
                .ifPresent(existingUser -> {
                    if (!existingUser.getId().equals(id)) {
                        throw new RuntimeException("Mobile number already exists");
                    }
                });

        doctor.setFullName(request.getFullName());
        doctor.setMobile(request.getMobile());
        doctor.setEmail(request.getEmail());
        doctor.setVillage(request.getVillage());
        doctor.setState(request.getState());
        doctor.setPincode(request.getPincode());

        UserEntity updatedDoctor = userRepository.save(doctor);

        return mapToDetailsResponse(updatedDoctor);
    }

    @Override
    @Transactional
    public DoctorDetailsResponse updateDoctorStatus(Long id, UpdateDoctorStatusRequest request) {

        UserEntity doctor = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        if (doctor.getRole() != Role.DOCTOR) {
            throw new RuntimeException("User is not a doctor");
        }

        doctor.setActive(!request.getBlocked());

        UserEntity updatedDoctor = userRepository.save(doctor);

        return mapToDetailsResponse(updatedDoctor);
    }

    private DoctorListResponse mapToListResponse(UserEntity doctor) {

        return DoctorListResponse.builder()
                .id(doctor.getId())
                .userId(doctor.getUserId() != null ? doctor.getUserId().toString() : null)
                .fullName(doctor.getFullName())
                .mobile(doctor.getMobile())
                .email(doctor.getEmail())
                .village(doctor.getVillage())
                .state(doctor.getState())
                .pincode(doctor.getPincode())
                .role(doctor.getRole().name())
                .active(doctor.isActive())
                .build();
    }

    private DoctorDetailsResponse mapToDetailsResponse(UserEntity doctor) {

        return DoctorDetailsResponse.builder()
                .id(doctor.getId())
                .userId(doctor.getUserId() != null ? doctor.getUserId().toString() : null)
                .fullName(doctor.getFullName())
                .mobile(doctor.getMobile())
                .email(doctor.getEmail())
                .village(doctor.getVillage())
                .state(doctor.getState())
                .pincode(doctor.getPincode())
                .role(doctor.getRole().name())
                .active(doctor.isActive())
                .deleted(doctor.isDeleted())
                .build();
    }
}