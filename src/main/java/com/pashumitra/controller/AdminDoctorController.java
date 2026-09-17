package com.pashumitra.controller;

import com.pashumitra.dto.DoctorDetailsResponse;
import com.pashumitra.dto.DoctorListResponse;
import com.pashumitra.dto.UpdateDoctorRequest;
import com.pashumitra.dto.UpdateDoctorStatusRequest;
import com.pashumitra.service.AdminDoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/doctors")
@RequiredArgsConstructor
public class AdminDoctorController {

    private final AdminDoctorService adminDoctorService;

    @GetMapping
    public ResponseEntity<List<DoctorListResponse>> getAllDoctors() {

        return ResponseEntity.ok(adminDoctorService.getAllDoctors());
    }
    @GetMapping("/{id}")
    public ResponseEntity<DoctorDetailsResponse> getDoctorById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(adminDoctorService.getDoctorById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<DoctorDetailsResponse> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDoctorRequest request
    ) {
        return ResponseEntity.ok(adminDoctorService.updateDoctor(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DoctorDetailsResponse> updateDoctorStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDoctorStatusRequest request
    ) {
        return ResponseEntity.ok(adminDoctorService.updateDoctorStatus(id, request));
    }
}