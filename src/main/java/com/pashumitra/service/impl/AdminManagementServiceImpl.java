package com.pashumitra.service.impl;


import com.pashumitra.dto.AdminManagementRequest;
import com.pashumitra.dto.AdminManagementResponse;
import com.pashumitra.dto.AdminStatusRequest;
import com.pashumitra.entity.AdminUserEntity;
import com.pashumitra.repository.AdminUserRepository;
import com.pashumitra.service.AdminManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminManagementServiceImpl
        implements AdminManagementService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<AdminManagementResponse> getAllAdmins() {

        return adminUserRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }
    @Override
    public AdminManagementResponse getAdminById(Long id) {

        AdminUserEntity admin = adminUserRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Admin not found with id: " + id));
        return mapToResponse(admin);
    }

    @Override
    @Transactional
    public AdminManagementResponse createAdmin(AdminManagementRequest request) {

        String email = request.getEmail().trim();

        if (adminUserRepository.existsByEmail(email)) {
            throw new RuntimeException("Admin email already exists.");
        }

        if (request.getMobile() != null && !request.getMobile().trim().isEmpty() && adminUserRepository.existsByMobile(request.getMobile().trim())) {

            throw new RuntimeException("Admin mobile already exists.");
        }

        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {

            throw new RuntimeException("Password is required when creating an Admin.");
        }

        AdminUserEntity admin = AdminUserEntity.builder()
                .fullName(request.getFullName().trim())
                .email(email)
                .mobile(request.getMobile() != null && !request.getMobile().trim().isEmpty() ? request.getMobile().trim() : null)
                .password(passwordEncoder.encode(request.getPassword()))
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        AdminUserEntity savedAdmin = adminUserRepository.save(admin);

        return mapToResponse(savedAdmin);
    }

    @Override
    @Transactional
    public AdminManagementResponse updateAdmin(Long id, AdminManagementRequest request) {

        AdminUserEntity admin = adminUserRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Admin not found with id: " + id));

        String email = request.getEmail().trim();

        adminUserRepository.findByEmail(email)
                .ifPresent(existingAdmin -> {
                    if (!existingAdmin.getId().equals(id)) {
                        throw new RuntimeException("Admin email already exists.");
                    }
                });

        if (request.getMobile() != null &&
                !request.getMobile().trim().isEmpty()) {

            String mobile = request.getMobile().trim();

            adminUserRepository.findByMobile(mobile)
                    .ifPresent(existingAdmin -> {
                        if (!existingAdmin.getId().equals(id)) {
                            throw new RuntimeException("Admin mobile already exists.");
                        }
                    });

            admin.setMobile(mobile);

        } else {
            admin.setMobile(null);
        }

        admin.setFullName(request.getFullName().trim());
        admin.setEmail(email);

        if (request.getPassword() != null && !request.getPassword().trim().isEmpty()) {

            admin.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        admin.setUpdatedAt(LocalDateTime.now());

        AdminUserEntity updatedAdmin = adminUserRepository.save(admin);

        return mapToResponse(updatedAdmin);
    }

    @Override
    @Transactional
    public AdminManagementResponse updateAdminStatus(Long id, AdminStatusRequest request) {

        AdminUserEntity admin = adminUserRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));

        admin.setActive(request.getActive());
        admin.setUpdatedAt(LocalDateTime.now());

        AdminUserEntity updatedAdmin = adminUserRepository.save(admin);

        return mapToResponse(updatedAdmin);
    }

    @Override
    @Transactional
    public void deleteAdmin(Long id) {
        AdminUserEntity admin = adminUserRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
        adminUserRepository.delete(admin);
    }

    private AdminManagementResponse mapToResponse(AdminUserEntity admin) {

        return AdminManagementResponse.builder()
                .id(admin.getId())
                .adminId(admin.getAdminId() != null ? admin.getAdminId().toString() : null)
                .fullName(admin.getFullName())
                .email(admin.getEmail())
                .mobile(admin.getMobile())
                .role("ADMIN")
                .active(admin.isActive())
                .lastLogin(admin.getLastLogin() != null ? admin.getLastLogin().toString() : null)
                .createdAt(admin.getCreatedAt() != null ? admin.getCreatedAt().toString() : null)
                .updatedAt(admin.getUpdatedAt() != null ? admin.getUpdatedAt().toString() : null)
                .build();
    }
}