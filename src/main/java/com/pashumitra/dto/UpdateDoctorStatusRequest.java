package com.pashumitra.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateDoctorStatusRequest {

    @NotNull(message = "Blocked status is required")
    private Boolean blocked;
}