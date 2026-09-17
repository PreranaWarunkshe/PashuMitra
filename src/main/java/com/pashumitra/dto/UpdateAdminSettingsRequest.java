package com.pashumitra.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateAdminSettingsRequest {

    @NotBlank(message = "System name is required")
    private String systemName;

    private boolean maintenanceMode;

    private boolean notificationsEnabled;

    private boolean appointmentBookingEnabled;
}