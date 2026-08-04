package com.pashumitra.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalResponse {

    private Long id;
    private String animalName;
    private String animalType; 
    private String breed;
    private Integer age;
    private String gender;
    private Double weight;
    private String color;
    private String tagNumber;
    private String healthStatus;
    private String photoUrl;
    private Long farmerId;
    private String farmerName;
}