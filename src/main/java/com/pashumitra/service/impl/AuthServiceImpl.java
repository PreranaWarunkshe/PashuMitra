package com.pashumitra.service.impl;

import com.pashumitra.dto.ApiResponse;
import com.pashumitra.dto.LoginRequest;
import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.dto.UserResponse;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.security.JwtService;
import com.pashumitra.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    //  REGISTER

    @Override
    public ApiResponse register(RegisterRequest request) {
        try {
            if (userRepository.existsByEmail(request.getEmail())) {
                return ApiResponse.builder()
                        .success(false)
                        .message("Email already exists")
                        .build();
            }
            if (userRepository.existsByMobile(request.getMobile())) {
                return ApiResponse.builder()
                        .success(false)
                        .message("Mobile already exists")
                        .build();
            }
            UserEntity user = UserEntity.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .mobile(request.getMobile())
                    .village(request.getVillage())
                    .pincode(request.getPincode())
                    .state(request.getState())
                    .password(
                            passwordEncoder.encode(
                                    request.getPassword()
                            )
                    )
                    .role(request.getRole())
                    .build();
            userRepository.save(user);
            return ApiResponse.builder()
                    .success(true)
                    .message("User Registered Successfully")
                    .build();

        } catch (Exception e) {
            return ApiResponse.builder()
                    .success(false)
                    .message("Registration failed : " + e.getMessage())
                    .build();
        }
    }

    // LOGIN
    @Override
    public UserResponse login(LoginRequest request) {
        try {
            UserEntity user = userRepository
                    .findByEmailOrMobile(

                            request.getEmailOrMobile(),

                            request.getEmailOrMobile()

                    )
                    .orElseThrow(
                            () -> new RuntimeException(
                                    "User not found"
                            )
                    );
            authenticationManager.authenticate(

                    new UsernamePasswordAuthenticationToken(

                            request.getEmailOrMobile(),

                            request.getPassword()

                    )
            );
            UserDetails userDetails = User.builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .authorities(new ArrayList<>())
                    .build();

            String token = jwtService.generateToken(userDetails);
            return UserResponse.builder()

                    .id(user.getId())

                    .fullName(user.getFullName())

                    .email(user.getEmail())

                    .mobile(user.getMobile())

                    .village(user.getVillage())

                    .pincode(user.getPincode())

                    .state(user.getState())

                    .role(user.getRole())

                    .accessToken(token)

                    .build();


        } catch (Exception e) {
            throw new RuntimeException(
                    "Invalid email/mobile or password"
            );

        }

    }

}