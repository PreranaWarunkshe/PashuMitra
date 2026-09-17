package com.pashumitra.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkProductionResponse {

    private Long id;

    private Long animalId;

    private String animalName;

    private String tagNumber;

    private LocalDate productionDate;

    private Double morningLiters;

    private Double eveningLiters;

    private Double totalLiters;
}