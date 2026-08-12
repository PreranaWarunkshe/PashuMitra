package com.pashumitra.dto;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VaccinationResponse {

    private Long id;

    private Long farmerId;
    private String farmerName;

    private Long animalId;
    private String animalName;

    private String vaccineName;

    private LocalDate vaccinationDate;

    private LocalDate nextDueDate;

    private String veterinarianName;

    private String remarks;
}