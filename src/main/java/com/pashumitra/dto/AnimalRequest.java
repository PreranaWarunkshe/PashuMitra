package com.pashumitra.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalRequest {

    @NotBlank(message = "Animal name is required")
    private String animalName;

    @NotBlank(message = "Animal type is required")
    private String animalType;

    @NotBlank(message = "Breed is required")
    private String breed;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age cannot be negative")
    private Integer age;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotNull(message = "Weight is required")
    @Min(value = 1, message = "Weight must be greater than 0")
    private Double weight;

    @NotBlank(message = "Color is required")
    private String color;

    @NotBlank(message = "Tag number is required")
    private String tagNumber;

    @NotBlank(message = "Health status is required")
    private String healthStatus;

    // Store image URL or file path
    private String photoUrl;

}
