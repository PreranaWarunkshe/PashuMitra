package com.pashumitra.service.impl;

import com.pashumitra.dto.AdminProfileResponse;
import com.pashumitra.dto.ChangeAdminPasswordRequest;
import com.pashumitra.dto.UpdateAdminProfileRequest;
import com.pashumitra.entity.AdminUserEntity;
import com.pashumitra.repository.AdminUserRepository;
import com.pashumitra.service.AdminProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminProfileServiceImpl implements AdminProfileService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public AdminProfileResponse getProfile() {
        AdminUserEntity admin = getCurrentAdmin();
        return mapToResponse(admin);
    }

    @Override
    @Transactional
    public AdminProfileResponse updateProfile(UpdateAdminProfileRequest request) {
        AdminUserEntity admin = getCurrentAdmin();

        // Check email belongs to another admin
        adminUserRepository.findByEmail(request.getEmail())
                .ifPresent(existingAdmin -> {
                    if (!existingAdmin.getId().equals(admin.getId())) {
                        throw new RuntimeException("Email already exists");
                    }
                });

        // Check mobile belongs to another admin
        if (request.getMobile() != null && !request.getMobile().trim().isEmpty()) {
            adminUserRepository.findByMobile(request.getMobile())
                    .ifPresent(existingAdmin -> {
                        if (!existingAdmin.getId().equals(admin.getId())) {
                            throw new RuntimeException("Mobile number already exists");
                        }
                    });
        }
        admin.setFullName(request.getFullName().trim());
        admin.setEmail(request.getEmail().trim());

        if (request.getMobile() != null && !request.getMobile().trim().isEmpty()) {
            admin.setMobile(request.getMobile().trim());

        } else {
            admin.setMobile(null);
        }

        AdminUserEntity updatedAdmin = adminUserRepository.save(admin);
        return mapToResponse(updatedAdmin);
    }

    @Override
    @Transactional
    public void changePassword(ChangeAdminPasswordRequest request) {
        AdminUserEntity admin = getCurrentAdmin();
        if (!passwordEncoder.matches(request.getCurrentPassword(), admin.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }
        if (passwordEncoder.matches(request.getNewPassword(), admin.getPassword())) {
            throw new RuntimeException("New password must be different from current password");
        }
        admin.setPassword(passwordEncoder.encode(request.getNewPassword())
        );
        adminUserRepository.save(admin);
    }

    private AdminUserEntity getCurrentAdmin() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {

            throw new RuntimeException("Admin authentication required");
        }

        AdminUserEntity admin = adminUserRepository.findByEmail(authentication.getName())
                        .orElseThrow(() ->
                                new RuntimeException("Admin not found"));
        if (!admin.isActive()) {
            throw new RuntimeException("Admin account is inactive");
        }

        return admin;
    }

    private AdminProfileResponse mapToResponse(AdminUserEntity admin) {

        return AdminProfileResponse.builder()
                .id(admin.getId())
                .adminId(admin.getAdminId() != null ? admin.getAdminId().toString() : null)
                .fullName(admin.getFullName())
                .email(admin.getEmail())
                .mobile(admin.getMobile())
                .role("ADMIN")
                .active(admin.isActive())
                .build();
    }
}