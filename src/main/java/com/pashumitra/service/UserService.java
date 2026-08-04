
package com.pashumitra.service;

import com.pashumitra.dto.ApiResponse;
import com.pashumitra.dto.LoginRequest;
import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.dto.UserResponse;
import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;

import java.util.List;

public interface UserService {


    ApiResponse register(RegisterRequest request);


    UserResponse login(LoginRequest request);


    List<UserEntity> getAllUsers();


    UserEntity getUserById(Long id);


    ApiResponse updateUser(Long id, RegisterRequest request);


    ApiResponse deleteUser(Long id);


    List<UserEntity> filterUsers(
            String fullName,
            String mobile,
            String email,
            String village,
            String pincode,
            String state,
            Role role
    );

}