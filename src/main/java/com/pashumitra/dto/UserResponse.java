package com.pashumitra.dto;

import com.pashumitra.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;

    private UUID userId;

    private String fullName;

    private String mobile;

    private String email;

    private String village;

    private String state;

    private String pincode;

    private Role role;

    private boolean active;

    private boolean deleted;

    private LocalDateTime lastLogin;

    private String accessToken;

    private String refreshToken;
}