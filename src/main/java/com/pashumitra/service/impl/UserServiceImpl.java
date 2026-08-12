package com.pashumitra.service.impl;

import com.pashumitra.dto.ApiResponse;
import com.pashumitra.dto.LoginRequest;
import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.dto.UserResponse;
import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.mapper.UserMapper;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.security.JwtService;
import com.pashumitra.service.UserService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.ArrayList;
import com.pashumitra.dto.UserFilterRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;


    @Override
    public ApiResponse register(RegisterRequest request) {

        try {


            if (userRepository.existsByEmail(request.getEmail())) {

                return new ApiResponse(false,
                        "Email already exists");

            }
            if (userRepository.existsByMobile(request.getMobile())) {

                return new ApiResponse(false,
                        "Mobile number already exists");

            }

            UserEntity user = UserMapper.toEntity(request);
            user.setPassword(request.getPassword());
            userRepository.save(user);
            user.setPassword(request.getPassword());
            userRepository.save(user);
            return new ApiResponse(true,
                    "User Registered Successfully");


        } catch (Exception e) {

            e.printStackTrace();
            throw new RuntimeException("Unable to Register user. Please try again.", e);
        }
    }

    @Override
    public UserResponse login(LoginRequest request) {

        try {
            UserEntity user = null;
            if (request.getEmailOrMobile().contains("@")) {
                user = userRepository
                        .findByEmail(request.getEmailOrMobile())
                        .orElse(null);
            } else {
                user = userRepository
                        .findByMobile(request.getEmailOrMobile())
                        .orElse(null);
            }
            if (user == null) {

                return null;

            }

            UserDetails userDetails = User.builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .authorities(new ArrayList<>())
                    .build();

            String token = jwtService.generateToken(userDetails);

            if (token == null || token.isEmpty()) {
                throw new RuntimeException("Token generation failed");
            }

            UserResponse response = UserMapper.toResponse(user);

            response.setAccessToken(token);

            user.setLastLogin(LocalDateTime.now());

            userRepository.save(user);

            return response;
        }

        catch (Exception e) {
            throw new RuntimeException(
                    "Unable to login. Please try again."
            );
        }
    }
    @Override
    public UserEntity findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    @Override
    public List<UserEntity> getAllUsers() {
        try {
            return userRepository.findByDeletedFalse();
        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to fetch users."
            );
        }
    }
    @Override
    public UserEntity getUserById(Long id) {
        try {
            return userRepository
                    .findByIdAndDeletedFalse(id)
                    .orElse(null);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to fetch user."
            );
        }
    }

    @Override
    public ApiResponse updateUser(Long id, RegisterRequest request) {

        try {

            UserEntity user = userRepository
                    .findByIdAndDeletedFalse(id)
                    .orElseThrow(() ->
                            new IllegalArgumentException("User Not Found"));

            if (!user.getEmail().equalsIgnoreCase(request.getEmail().trim())
                    && userRepository.existsByEmail(request.getEmail().trim())) {
                throw new IllegalArgumentException("Email already exists");
            }

            if (!user.getMobile().equals(request.getMobile().trim())
                    && userRepository.existsByMobile(request.getMobile().trim())) {
                throw new IllegalArgumentException("Mobile number already exists");
            }

            UserMapper.updateEntity(user, request);

            userRepository.save(user);

            return new ApiResponse(true, "User Updated Successfully");

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Unable to update user.");
        }
    }

    @Override
    public ApiResponse deleteUser(Long id) {
        try {
            UserEntity user = userRepository
                    .findById(id)
                    .orElse(null);
            if (user == null) {
                return new ApiResponse(false,
                        "User Not Found");
            }
            user.setDeleted(true);
            user.setActive(false);
            userRepository.save(user);
            return new ApiResponse(true,
                    "User Deleted Successfully");
        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to delete user."
            );
        }
    }

    @Override
    public List<UserEntity> filterUsers(UserFilterRequest request) {

        try {

            return userRepository.filterUsers(
                    request.getFullName(),
                    request.getMobile(),
                    request.getEmail(),
                    request.getVillage(),
                    request.getPincode(),
                    request.getState(),
                    request.getRole()
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to filter users.",
                    e
            );
        }
    }
}


