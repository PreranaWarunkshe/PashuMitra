package com.pashumitra.service;

import com.pashumitra.dto.AdminSettingsResponse;
import com.pashumitra.dto.UpdateAdminSettingsRequest;

public interface AdminSettingsService {

    AdminSettingsResponse getSettings();

    AdminSettingsResponse updateSettings(
            UpdateAdminSettingsRequest request
    );
}