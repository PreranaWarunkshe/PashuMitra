package com.pashumitra.service.impl;

import com.pashumitra.dto.MilkProductionGraphResponse;
import com.pashumitra.dto.MilkProductionRequest;
import com.pashumitra.dto.MilkProductionResponse;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.MilkProductionEntity;
import com.pashumitra.repository.AnimalRepository;
import com.pashumitra.repository.MilkProductionRepository;
import com.pashumitra.service.MilkProductionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.ZoneId;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MilkProductionServiceImpl implements MilkProductionService {

    private final MilkProductionRepository milkProductionRepository;
    private final AnimalRepository animalRepository;

    // =========================================================
    // ADD / UPDATE MILK PRODUCTION
    // =========================================================

    @Override
    public MilkProductionResponse saveMilkProduction(
            MilkProductionRequest request) {

        // Find animal
        AnimalEntity animal = animalRepository
                .findById(request.getAnimalId())
                .orElseThrow(() ->
                        new RuntimeException("Animal not found with id: "
                                + request.getAnimalId()));

        // Check whether record already exists
        // for same animal and same date
        MilkProductionEntity milkProduction =
                milkProductionRepository
                        .findByAnimalAndProductionDate(
                                animal,
                                request.getProductionDate()
                        )
                        .orElse(null);

        // Create new record
        if (milkProduction == null) {

            milkProduction = new MilkProductionEntity();

            milkProduction.setAnimal(animal);

            milkProduction.setProductionDate(
                    request.getProductionDate()
            );
        }
        // Morning milk
        milkProduction.setMorningLiters(
                request.getMorningLiters() != null
                        ? request.getMorningLiters()
                        : 0.0
        );

        // Evening milk
        milkProduction.setEveningLiters(
                request.getEveningLiters() != null
                        ? request.getEveningLiters()
                        : 0.0
        );

        // Save
        MilkProductionEntity saved =
                milkProductionRepository.save(milkProduction);

        return mapToResponse(saved);
    }
    // =========================================================
    // GET ALL MILK PRODUCTION
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MilkProductionResponse> getAllMilkProduction() {

        return milkProductionRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    // =========================================================
    // GET ANIMAL-WISE MILK PRODUCTION
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MilkProductionResponse> getAnimalMilkProduction(
            Long animalId) {

        AnimalEntity animal = animalRepository
                .findById(animalId)
                .orElseThrow(() ->
                        new RuntimeException("Animal not found with id: "
                                + animalId));

        return milkProductionRepository
                .findByAnimalOrderByProductionDateDesc(animal)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    // =========================================================
    // GET MILK PRODUCTION BY DATE
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MilkProductionResponse> getMilkProductionByDate(
            LocalDate date) {

        return milkProductionRepository
                .findByProductionDate(date)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    // =========================================================
    // GET MILK PRODUCTION BETWEEN DATES
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MilkProductionResponse> getMilkProductionBetweenDates(
            LocalDate startDate,
            LocalDate endDate) {

        return milkProductionRepository
                .findByProductionDateBetweenOrderByProductionDateAsc(
                        startDate,
                        endDate
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    // =========================================================
    // TODAY'S TOTAL MILK
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public Double getTodayTotalMilk() {

        LocalDate today = LocalDate.now(
                ZoneId.of("Asia/Kolkata")
        );

        List<MilkProductionEntity> records =
                milkProductionRepository
                        .findByProductionDate(today);

        return getTotalMilkForRecords(records);
    }

    // =========================================================
    // TOTAL MILK BETWEEN DATES
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public Double getTotalMilkBetweenDates(
            LocalDate startDate,
            LocalDate endDate) {

        List<MilkProductionEntity> records =
                milkProductionRepository
                        .findByProductionDateBetweenOrderByProductionDateAsc(
                                startDate,
                                endDate
                        );

        return getTotalMilkForRecords(records);
    }
    // =========================================================
    // CALCULATE TOTAL MILK
    // =========================================================

    private Double getTotalMilkForRecords(
            List<MilkProductionEntity> records) {

        return records.stream()
                .mapToDouble(record -> {

                    double morning =
                            record.getMorningLiters() != null
                                    ? record.getMorningLiters()
                                    : 0.0;

                    double evening =
                            record.getEveningLiters() != null
                                    ? record.getEveningLiters()
                                    : 0.0;

                    return morning + evening;
                })
                .sum();
    }
    // =========================================================
    // ENTITY → RESPONSE DTO
    // =========================================================

    private MilkProductionResponse mapToResponse(
            MilkProductionEntity milkProduction) {

        AnimalEntity animal =
                milkProduction.getAnimal();

        return MilkProductionResponse.builder()
                .id(milkProduction.getId())
                .animalId(animal.getId())
                .animalName(getAnimalName(animal))
                .tagNumber(animal.getTagNumber())
                .productionDate(
                        milkProduction.getProductionDate()
                )
                .morningLiters(
                        milkProduction.getMorningLiters()
                )
                .eveningLiters(
                        milkProduction.getEveningLiters()
                )
                .totalLiters(
                        milkProduction.getTotalLiters()
                )
                .build();
    }
    // =========================================================
    // GET ANIMAL NAME
    // =========================================================

    private String getAnimalName(AnimalEntity animal) {
        return "Animal";
    }

    // =========================================================
// PRODUCTION GRAPH
// =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<MilkProductionGraphResponse> getProductionGraph(
            LocalDate startDate,
            LocalDate endDate) {

        List<MilkProductionEntity> records =
                milkProductionRepository
                        .findByProductionDateBetweenOrderByProductionDateAsc(
                                startDate,
                                endDate
                        );

        return records.stream()
                .map(record ->
                        MilkProductionGraphResponse.builder()
                                .date(record.getProductionDate())
                                .totalLiters(
                                        (record.getMorningLiters() != null
                                                ? record.getMorningLiters()
                                                : 0.0)
                                                +
                                                (record.getEveningLiters() != null
                                                        ? record.getEveningLiters()
                                                        : 0.0)
                                )
                                .build()
                )
                .toList();
    }
}