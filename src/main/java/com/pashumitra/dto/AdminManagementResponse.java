package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminManagementResponse {

    private Long id;

    private String adminId;

    private String fullName;

    private String email;

    private String mobile;

    private String role;

    private boolean active;

    private String lastLogin;

    private String createdAt;

    private String updatedAt;
}
