package com.pashumitra.controller;
import com.pashumitra.dto.FarmerDetailsResponse;
import com.pashumitra.dto.FarmerListResponse;
import com.pashumitra.dto.UpdateFarmerRequest;
import com.pashumitra.dto.UpdateFarmerStatusRequest;
import com.pashumitra.service.AdminFarmerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/admin/farmers")
@RequiredArgsConstructor
public class AdminFarmerController {

    private final AdminFarmerService adminFarmerService;

    @GetMapping
    public ResponseEntity<List<FarmerListResponse>> getAllFarmers() {

        return ResponseEntity.ok(adminFarmerService.getAllFarmers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<FarmerDetailsResponse> getFarmerById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(adminFarmerService.getFarmerById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<FarmerDetailsResponse> updateFarmer(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFarmerRequest request
    ) {
        return ResponseEntity.ok(adminFarmerService.updateFarmer(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<FarmerDetailsResponse> updateFarmerStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFarmerStatusRequest request
    ) {
        return ResponseEntity.ok(adminFarmerService.updateFarmerStatus(id, request));
    }
}