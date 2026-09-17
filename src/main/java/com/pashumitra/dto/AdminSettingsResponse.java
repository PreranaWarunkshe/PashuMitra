package com.pashumitra.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminSettingsResponse {

    private String systemName;
    private boolean maintenanceMode;
    private boolean notificationsEnabled;
    private boolean appointmentBookingEnabled;
}