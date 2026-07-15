package com.pashumitra.service.impl;

import com.pashumitra.dto.request.LoginRequest;
import com.pashumitra.dto.request.RegisterRequest;
import com.pashumitra.dto.response.ApiResponse;
import com.pashumitra.dto.response.UserResponse;
import com.pashumitra.entity.User;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    // Register User
    @Override
    public ApiResponse register(RegisterRequest request) {

        User user = new User();

        user.setFullName(request.getFullName());
        user.setMobile(request.getMobile());
        user.setEmail(request.getEmail());
        user.setVillage(request.getVillage());
        user.setPincode(request.getPincode());
        user.setState(request.getState());
        user.setRole(request.getRole());
        user.setPassword(request.getPassword());

        userRepository.save(user);

        return new ApiResponse(true, "User Registered Successfully");
    }

    // Login User
    @Override
    public UserResponse login(LoginRequest request) {

        User user = userRepository.findByEmailAndPassword(
                request.getEmail(),
                request.getPassword()
        );

        if (user == null) {
            return new UserResponse(false, "Invalid Email or Password", null);
        }

        return new UserResponse(true, "Login Successful", user);
    }

    // Get All Users
    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    // Get User By Id
    @Override
    public User getUserById(Long id) {

        return userRepository.findById(id).orElse(null);
    }

    // Update User
    @Override
    public ApiResponse updateUser(Long id, RegisterRequest request) {

        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return new ApiResponse(false, "User Not Found");
        }

        user.setFullName(request.getFullName());
        user.setMobile(request.getMobile());
        user.setEmail(request.getEmail());
        user.setVillage(request.getVillage());
        user.setPincode(request.getPincode());
        user.setState(request.getState());
        user.setRole(request.getRole());
        user.setPassword(request.getPassword());

        userRepository.save(user);

        return new ApiResponse(true, "User Updated Successfully");
    }

    // Delete User
    @Override
    public ApiResponse deleteUser(Long id) {

        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return new ApiResponse(false, "User Not Found");
        }

        userRepository.delete(user);

        return new ApiResponse(true, "User Deleted Successfully");
    }
}