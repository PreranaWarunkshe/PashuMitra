package com.pashumitra.controller;
import com.pashumitra.dto.AdminManagementRequest;
import com.pashumitra.dto.AdminManagementResponse;
import com.pashumitra.dto.AdminStatusRequest;
import com.pashumitra.service.AdminManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/admins")
@RequiredArgsConstructor
public class AdminManagementController {

    private final AdminManagementService adminManagementService;
    @GetMapping
    public ResponseEntity<List<AdminManagementResponse>> getAllAdmins() {

        return ResponseEntity.ok(
                adminManagementService.getAllAdmins()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<AdminManagementResponse> getAdminById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                adminManagementService.getAdminById(id)
        );
    }
    // Create new Admin
    @PostMapping
    public ResponseEntity<AdminManagementResponse> createAdmin(
            @Valid @RequestBody AdminManagementRequest request
    ) {
        return ResponseEntity.ok(
                adminManagementService.createAdmin(request)
        );
    }
    // Update Admin
    @PutMapping("/{id}")
    public ResponseEntity<AdminManagementResponse> updateAdmin(
            @PathVariable Long id,
            @Valid @RequestBody AdminManagementRequest request
    ) {
        return ResponseEntity.ok(
                adminManagementService.updateAdmin(id, request));
    }
    // Activate / Deactivate Admin
    @PatchMapping("/{id}/status")
    public ResponseEntity<AdminManagementResponse> updateAdminStatus(
            @PathVariable Long id,
            @Valid @RequestBody AdminStatusRequest request
    ) {
        return ResponseEntity.ok(
                adminManagementService.updateAdminStatus(id, request));
    }
    // Delete Admin
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAdmin(
            @PathVariable Long id
    ) {
        adminManagementService.deleteAdmin(id);
        return ResponseEntity.ok(
                "Admin deleted successfully");
    }
}