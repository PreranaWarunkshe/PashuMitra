package com.pashumitra.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorProfileRequest {

    private String photoUrl;

    @NotBlank(message = "Degree is required")
    private String degree;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    private String clinicName;

    private String clinicAddress;

    private String clinicContact;

    private String experience;

    private String registrationNumber;

    private String about;

    private Boolean available;
}