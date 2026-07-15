package com.pashumitra.service;

import com.pashumitra.dto.request.LoginRequest;
import com.pashumitra.dto.request.RegisterRequest;
import com.pashumitra.dto.response.ApiResponse;
import com.pashumitra.dto.response.UserResponse;
import com.pashumitra.entity.User;

import java.util.List;

public interface UserService {

    ApiResponse register(RegisterRequest request);

    UserResponse login(LoginRequest request);

    List<User> getAllUsers();

    User getUserById(Long id);

    ApiResponse updateUser(Long id, RegisterRequest request);

    ApiResponse deleteUser(Long id);
}