package com.pashumitra.dto;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthHistoryResponse {

    private Long id;

    private Long animalId;

    private String animalName;

    private String disease;

    private String symptoms;

    private String diagnosis;

    private String treatment;

    private String medicine;

    private String doctorName;

    private LocalDate visitDate;

    private LocalDate nextVisitDate;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}