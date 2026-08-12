package com.pashumitra.dto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {

    private Long id;

    private Long animalId;

    private String animalName;

    private String reportTitle;

    private String description;

    private String diagnosis;

    private String treatment;

    private String doctorName;

    private String fileUrl;

    private LocalDate reportDate;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}