package com.pashumitra.service;
import com.pashumitra.dto.MilkProductionRequest;
import com.pashumitra.dto.MilkProductionResponse;
import com.pashumitra.dto.MilkProductionGraphResponse;
import java.time.LocalDate;
import java.util.List;

public interface MilkProductionService {

    // Add or update milk production for an animal on a particular date
    MilkProductionResponse saveMilkProduction(
            MilkProductionRequest request
    );

    // Get all milk production records of the farmer
    List<MilkProductionResponse> getAllMilkProduction();

    // Get milk production history of a particular animal
    List<MilkProductionResponse> getAnimalMilkProduction(
            Long animalId
    );

    List<MilkProductionGraphResponse> getProductionGraph(
            LocalDate startDate,
            LocalDate endDate
    );

    // Get milk production for a particular date
    List<MilkProductionResponse> getMilkProductionByDate(
            LocalDate date
    );

    // Get milk production between two dates
    List<MilkProductionResponse> getMilkProductionBetweenDates(
            LocalDate startDate,
            LocalDate endDate
    );

    // Get today's total milk production
    Double getTodayTotalMilk();

    // Get total milk production for a date range
    Double getTotalMilkBetweenDates(
            LocalDate startDate,
            LocalDate endDate
    );
}