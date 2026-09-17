
package com.pashumitra.controller;

import com.pashumitra.dto.AdminLoginRequest;
import com.pashumitra.dto.AdminLoginResponse;
import com.pashumitra.dto.AdminRegisterRequest;
import com.pashumitra.service.AdminAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/auth")
@RequiredArgsConstructor
public class AdminAuthController {

    private final AdminAuthService adminAuthService;
    @PostMapping("/login")
    public ResponseEntity<AdminLoginResponse> login(
            @Valid @RequestBody AdminLoginRequest request
    ) {
        return ResponseEntity.ok(adminAuthService.login(request));
    }
    @PostMapping("/register")
    public ResponseEntity<AdminLoginResponse> register(
            @Valid @RequestBody AdminRegisterRequest request
    ) {
        return ResponseEntity.ok(adminAuthService.register(request));
    }
}

