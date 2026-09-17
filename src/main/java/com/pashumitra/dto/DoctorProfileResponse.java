package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorProfileResponse {

    private Long id;

    // User details
    private Long doctorId;
    private String userId;

    private String fullName;
    private String mobile;
    private String email;

    // Address details from UserEntity
    private String village;
    private String state;
    private String pincode;

    // Professional details
    private String photoUrl;
    private String degree;
    private String specialization;

    private String clinicName;
    private String clinicAddress;
    private String clinicContact;

    private String experience;
    private String registrationNumber;

    private String about;

    private Boolean available;
}