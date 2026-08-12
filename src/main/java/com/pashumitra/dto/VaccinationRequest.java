package com.pashumitra.dto;



import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

        import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VaccinationRequest {

    @NotNull(message = "Animal Id is required")
    private Long animalId;

    @NotBlank(message = "Vaccine Name is required")
    private String vaccineName;

    @NotNull(message = "Vaccination Date is required")
    private LocalDate vaccinationDate;

    @NotNull(message = "Next Due Date is required")
    @FutureOrPresent(message = "Next Due Date cannot be in the past")
    private LocalDate nextDueDate;

    @NotBlank(message = "Veterinarian Name is required")
    private String veterinarianName;

    private String remarks;

}