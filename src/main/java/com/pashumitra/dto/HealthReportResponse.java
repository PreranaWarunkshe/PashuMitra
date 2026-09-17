package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthReportResponse {

    private Long id;

    private Long animalId;
    private String animalName;
    private String tagNumber;

    private Long farmerId;
    private String farmerName;

    private String doctorName;

    private String reportTitle;
    private String description;
    private String diagnosis;
    private String treatment;
    private String fileUrl;
    private String remarks;

    private LocalDate reportDate;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}