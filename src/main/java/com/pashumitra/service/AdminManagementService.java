package com.pashumitra.service;
import com.pashumitra.dto.AdminManagementRequest;
import com.pashumitra.dto.AdminManagementResponse;
import com.pashumitra.dto.AdminStatusRequest;

import java.util.List;

public interface AdminManagementService {

    List<AdminManagementResponse> getAllAdmins();

    AdminManagementResponse getAdminById(Long id);

    AdminManagementResponse createAdmin(
            AdminManagementRequest request
    );
    AdminManagementResponse updateAdmin(
            Long id,
            AdminManagementRequest request
    );
    AdminManagementResponse updateAdminStatus(
            Long id,
            AdminStatusRequest request
    );
    void deleteAdmin(Long id);
}