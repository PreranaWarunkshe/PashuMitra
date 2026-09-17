package com.pashumitra.service.impl;

import com.pashumitra.dto.FarmerDetailsResponse;
import com.pashumitra.dto.FarmerListResponse;
import com.pashumitra.dto.UpdateFarmerRequest;
import com.pashumitra.dto.UpdateFarmerStatusRequest;
import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.AdminFarmerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminFarmerServiceImpl implements AdminFarmerService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<FarmerListResponse> getAllFarmers() {

        return userRepository.findByDeletedFalse().stream()
                .filter(user -> user.getRole() == Role.FARMER)
                .map(this::mapToListResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public FarmerDetailsResponse getFarmerById(Long id) {

        UserEntity farmer = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Farmer not found")
                );

        if (farmer.getRole() != Role.FARMER) {
            throw new RuntimeException("User is not a farmer");
        }

        return mapToDetailsResponse(farmer);
    }

    @Override
    @Transactional
    public FarmerDetailsResponse updateFarmer(
            Long id,
            UpdateFarmerRequest request
    ) {

        UserEntity farmer = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Farmer not found"));

        if (farmer.getRole() != Role.FARMER) {
            throw new RuntimeException("User is not a farmer");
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

        farmer.setFullName(request.getFullName());
        farmer.setMobile(request.getMobile());
        farmer.setEmail(request.getEmail());
        farmer.setVillage(request.getVillage());
        farmer.setState(request.getState());
        farmer.setPincode(request.getPincode());

        UserEntity updatedFarmer = userRepository.save(farmer);

        return mapToDetailsResponse(updatedFarmer);
    }

    @Override
    @Transactional
    public FarmerDetailsResponse updateFarmerStatus(
            Long id,
            UpdateFarmerStatusRequest request
    ) {

        UserEntity farmer = userRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Farmer not found")
                );

        if (farmer.getRole() != Role.FARMER) {
            throw new RuntimeException("User is not a farmer");
        }

        farmer.setActive(!request.getBlocked());

        UserEntity updatedFarmer = userRepository.save(farmer);

        return mapToDetailsResponse(updatedFarmer);
    }

    private FarmerListResponse mapToListResponse(
            UserEntity farmer
    ) {

        return FarmerListResponse.builder()
                .id(farmer.getId())
                .userId(
                        farmer.getUserId() != null
                                ? farmer.getUserId().toString()
                                : null
                )
                .fullName(farmer.getFullName())
                .mobile(farmer.getMobile())
                .email(farmer.getEmail())
                .village(farmer.getVillage())
                .state(farmer.getState())
                .pincode(farmer.getPincode())
                .role(farmer.getRole().name())
                .active(farmer.isActive())
                .build();
    }

    private FarmerDetailsResponse mapToDetailsResponse(
            UserEntity farmer
    ) {

        return FarmerDetailsResponse.builder()
                .id(farmer.getId())
                .userId(
                        farmer.getUserId() != null
                                ? farmer.getUserId().toString()
                                : null
                )
                .fullName(farmer.getFullName())
                .mobile(farmer.getMobile())
                .email(farmer.getEmail())
                .village(farmer.getVillage())
                .state(farmer.getState())
                .pincode(farmer.getPincode())
                .role(farmer.getRole().name())
                .active(farmer.isActive())
                .deleted(farmer.isDeleted())
                .build();
    }
}