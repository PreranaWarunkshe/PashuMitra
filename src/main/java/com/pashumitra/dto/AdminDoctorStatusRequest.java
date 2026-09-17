package com.pashumitra.dto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminDoctorStatusRequest {

    @NotNull(message = "Active status is required")
    private Boolean active;
}