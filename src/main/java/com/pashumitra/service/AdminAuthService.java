package com.pashumitra.service;
import com.pashumitra.dto.AdminLoginRequest;
import com.pashumitra.dto.AdminLoginResponse;
import com.pashumitra.dto.AdminRegisterRequest;

public interface AdminAuthService {

    // Admin Login
    AdminLoginResponse login(AdminLoginRequest request);

    // First Admin Registration / Setup
    AdminLoginResponse register(AdminRegisterRequest request);
}
