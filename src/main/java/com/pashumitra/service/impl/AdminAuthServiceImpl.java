
package com.pashumitra.service.impl;

import com.pashumitra.dto.AdminLoginRequest;
import com.pashumitra.dto.AdminLoginResponse;
import com.pashumitra.dto.AdminRegisterRequest;
import com.pashumitra.entity.AdminUserEntity;
import com.pashumitra.repository.AdminUserRepository;
import com.pashumitra.security.JwtService;
import com.pashumitra.service.AdminAuthService;
import com.pashumitra.service.AdminUserDetailsService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AdminAuthServiceImpl implements AdminAuthService {

    private final AdminUserRepository adminUserRepository;
    private final AdminUserDetailsService adminUserDetailsService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public AdminLoginResponse login(AdminLoginRequest request) {
        String login = request.getEmailOrMobile().trim();

        AdminUserEntity admin = adminUserRepository.findByEmailOrMobile(login, login)
                .orElseThrow(() ->
                        new RuntimeException("Invalid email/mobile or password"));

        if (!admin.isActive()) {
            throw new RuntimeException("Admin account is inactive.");
        }
        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Invalid email/mobile or password");
        }
        UserDetails userDetails = adminUserDetailsService.loadUserByUsername(admin.getEmail());

        String accessToken = jwtService.generateToken(userDetails);
        admin.setLastLogin(LocalDateTime.now());

        adminUserRepository.save(admin);

        return AdminLoginResponse.builder()
                .message("Admin login successful")
                .accessToken(accessToken)
                .refreshToken(null)
                .tokenType("Bearer")
                .id(admin.getId())
                .adminId(admin.getAdminId() != null ? admin.getAdminId().toString() : null)
                .fullName(admin.getFullName())
                .email(admin.getEmail())
                .mobile(admin.getMobile())
                .role("ADMIN")
                .build();
    }
    @Override
    @Transactional
    public AdminLoginResponse register(AdminRegisterRequest request) {

        if (adminUserRepository.count() > 0) {
            throw new RuntimeException("Admin account already exists. Registration is not allowed.");
        }
        if (adminUserRepository.existsByEmail(request.getEmail().trim())) {
            throw new RuntimeException("Admin email already exists.");
        }
        if (request.getMobile() != null && !request.getMobile().trim().isEmpty() && adminUserRepository.existsByMobile(request.getMobile().trim())) {

            throw new RuntimeException(
                    "Admin mobile already exists."
            );
        }
        AdminUserEntity admin = AdminUserEntity.builder()
                .fullName(request.getFullName().trim())
                .email(request.getEmail().trim())
                .mobile(request.getMobile() != null && !request.getMobile().trim().isEmpty() ? request.getMobile().trim() : null)
                .password(passwordEncoder.encode(request.getPassword()))
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        admin = adminUserRepository.save(admin);

        UserDetails userDetails = adminUserDetailsService.loadUserByUsername(admin.getEmail());

        String accessToken = jwtService.generateToken(userDetails);

        return AdminLoginResponse.builder()
                .message("First Admin account created successfully")
                .accessToken(accessToken)
                .refreshToken(null)
                .tokenType("Bearer")
                .id(admin.getId())
                .adminId(admin.getAdminId() != null ? admin.getAdminId().toString() : null)
                .fullName(admin.getFullName())
                .email(admin.getEmail())
                .mobile(admin.getMobile())
                .role("ADMIN")
                .build();
    }
}
