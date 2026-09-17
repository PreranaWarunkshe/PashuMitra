package com.pashumitra.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateFarmerStatusRequest {

    @NotNull(message = "Blocked status is required")
    private Boolean blocked;
}