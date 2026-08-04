
package com.pashumitra.mapper;

import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.dto.UserResponse;
import com.pashumitra.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(RegisterRequest request) {

        return UserEntity.builder()
                .fullName(request.getFullName().trim())
                .mobile(request.getMobile().trim())
                .email(request.getEmail().trim())
                .village(request.getVillage().trim())
                .pincode(request.getPincode().trim())
                .state(request.getState().trim())
                .role(request.getRole())
                .password(request.getPassword())
                .active(true)
                .deleted(false)
                .build();
    }


    public static void updateEntity(UserEntity user, RegisterRequest request) {

        user.setFullName(request.getFullName().trim());
        user.setMobile(request.getMobile().trim());
        user.setEmail(request.getEmail().trim());
        user.setVillage(request.getVillage().trim());
        user.setPincode(request.getPincode().trim());
        user.setState(request.getState().trim());
        user.setRole(request.getRole());
        user.setPassword(request.getPassword());

    }

    public static UserResponse toResponse(UserEntity user) {


        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUserId(user.getUserId());
        response.setFullName(user.getFullName());
        response.setMobile(user.getMobile());
        response.setEmail(user.getEmail());
        response.setVillage(user.getVillage());
        response.setState(user.getState());
        response.setPincode(user.getPincode());
        response.setRole(user.getRole());
        response.setActive(user.isActive());
        response.setDeleted(user.isDeleted());
        response.setLastLogin(user.getLastLogin());
        return response;

    }

}


