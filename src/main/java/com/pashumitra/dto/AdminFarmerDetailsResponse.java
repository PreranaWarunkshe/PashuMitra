package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminFarmerDetailsResponse {

    private Long id;
    private String userId;
    private String fullName;
    private String email;
    private String mobile;
    private String role;
    private boolean active;
    private long totalAnimals;
    private long totalAppointments;
    private String createdAt;
    private String updatedAt;
}