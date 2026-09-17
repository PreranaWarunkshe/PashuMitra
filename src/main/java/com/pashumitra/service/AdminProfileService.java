package com.pashumitra.service;
import com.pashumitra.dto.AdminProfileResponse;
import com.pashumitra.dto.ChangeAdminPasswordRequest;
import com.pashumitra.dto.UpdateAdminProfileRequest;

public interface AdminProfileService {

    AdminProfileResponse getProfile();

    AdminProfileResponse updateProfile(
            UpdateAdminProfileRequest request
    );
    void changePassword(
            ChangeAdminPasswordRequest request
    );
}