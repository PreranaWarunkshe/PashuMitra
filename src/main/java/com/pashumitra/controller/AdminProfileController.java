package com.pashumitra.controller;
import com.pashumitra.dto.AdminProfileResponse;
import com.pashumitra.dto.ChangeAdminPasswordRequest;
import com.pashumitra.dto.UpdateAdminProfileRequest;
import com.pashumitra.service.AdminProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/profile")
@RequiredArgsConstructor
public class AdminProfileController {

    private final AdminProfileService adminProfileService;

    @GetMapping
    public ResponseEntity<AdminProfileResponse> getProfile() {
        return ResponseEntity.ok(
                adminProfileService.getProfile());
    }

    @PutMapping
    public ResponseEntity<AdminProfileResponse> updateProfile(
            @Valid @RequestBody UpdateAdminProfileRequest request
    ) {
        return ResponseEntity.ok(
                adminProfileService.updateProfile(request));
    }

    @PutMapping("/password")
    public ResponseEntity<String> changePassword(
            @Valid @RequestBody ChangeAdminPasswordRequest request
    ) {
        adminProfileService.changePassword(request);
        return ResponseEntity.ok(
                "Admin password changed successfully");
    }
}