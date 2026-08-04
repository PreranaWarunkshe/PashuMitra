package com.pashumitra.dto;
import com.pashumitra.entity.AppointmentStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentResponse {

    private Long id;

    private Long farmerId;
    private String farmerName;

    private Long doctorId;
    private String doctorName;

    private Long animalId;
    private String animalName;

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String reason;

    private String description;

    private AppointmentStatus status;
}