package com.pashumitra.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

        import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HealthHistoryRequest {

    @NotNull(message = "Animal Id is required")
    private Long animalId;

    @NotBlank(message = "Disease is required")
    private String disease;

    private String symptoms;

    private String diagnosis;

    private String treatment;

    private String medicine;

    private String doctorName;

    @NotNull(message = "Visit Date is required")
    private LocalDate visitDate;

    private LocalDate nextVisitDate;

    private String remarks;
}