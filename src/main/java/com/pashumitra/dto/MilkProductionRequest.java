package com.pashumitra.dto;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MilkProductionRequest {

    @NotNull(message = "Animal ID is required")
    private Long animalId;

    @NotNull(message = "Production date is required")
    private LocalDate productionDate;

    @DecimalMin(
            value = "0.0",
            inclusive = true,
            message = "Morning milk cannot be negative"
    )
    private Double morningLiters = 0.0;

    @DecimalMin(
            value = "0.0",
            inclusive = true,
            message = "Evening milk cannot be negative"
    )
    private Double eveningLiters = 0.0;
}