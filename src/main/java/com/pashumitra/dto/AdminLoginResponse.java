package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminLoginResponse {

    private String message;

    private String accessToken;

    private String refreshToken;

    private String tokenType;

    private Long id;

    // UUID
    private String adminId;

    private String fullName;

    private String email;

    private String mobile;

    private String role;
}