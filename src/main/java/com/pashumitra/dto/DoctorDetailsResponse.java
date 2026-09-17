package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDetailsResponse {

    private Long id;
    private String userId;
    private String fullName;
    private String mobile;
    private String email;
    private String village;
    private String state;
    private String pincode;
    private String role;
    private boolean active;
    private boolean deleted;
}