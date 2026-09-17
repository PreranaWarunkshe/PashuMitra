package com.pashumitra.controller;
import com.pashumitra.dto.AdminSettingsResponse;
import com.pashumitra.dto.UpdateAdminSettingsRequest;
import com.pashumitra.service.AdminSettingsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/settings")
@RequiredArgsConstructor
public class AdminSettingsController {

    private final AdminSettingsService adminSettingsService;

    @GetMapping
    public ResponseEntity<AdminSettingsResponse> getSettings() {
        return ResponseEntity.ok(
                adminSettingsService.getSettings()
        );
    }
    @PutMapping
    public ResponseEntity<AdminSettingsResponse> updateSettings(
            @Valid @RequestBody UpdateAdminSettingsRequest request
    ) {
        return ResponseEntity.ok(
                adminSettingsService.updateSettings(request));
    }
}