package com.pashumitra.service;

import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.dto.UserResponse;

import com.pashumitra.dto.ApiResponse;
import com.pashumitra.dto.LoginRequest;


public interface AuthService {

    ApiResponse register(RegisterRequest request);
    UserResponse login(LoginRequest request);

}