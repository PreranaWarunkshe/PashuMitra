package com.pashumitra.controller;
import com.pashumitra.dto.MilkProductionGraphResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDate;
import com.pashumitra.dto.MilkProductionRequest;
import com.pashumitra.dto.MilkProductionResponse;
import com.pashumitra.service.MilkProductionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/farmer/milk-production")
@RequiredArgsConstructor
public class MilkProductionController {

    private final MilkProductionService milkProductionService;

    // =========================================================
    // ADD / UPDATE MILK PRODUCTION
    // =========================================================

    @PostMapping
    public ResponseEntity<MilkProductionResponse> saveMilkProduction(
            @Valid @RequestBody MilkProductionRequest request) {

        MilkProductionResponse response =
                milkProductionService.saveMilkProduction(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // =========================================================
    // GET ALL MILK PRODUCTION
    // =========================================================

    @GetMapping
    public ResponseEntity<List<MilkProductionResponse>>
    getAllMilkProduction() {

        return ResponseEntity.ok(
                milkProductionService.getAllMilkProduction()
        );
    }

    // =========================================================
    // GET ANIMAL-WISE MILK PRODUCTION
    // =========================================================

    @GetMapping("/animal/{animalId}")
    public ResponseEntity<List<MilkProductionResponse>>
    getAnimalMilkProduction(
            @PathVariable Long animalId) {

        return ResponseEntity.ok(
                milkProductionService
                        .getAnimalMilkProduction(animalId)
        );
    }

    // =========================================================
    // GET MILK PRODUCTION BY DATE
    // =========================================================

    @GetMapping("/date/{date}")
    public ResponseEntity<List<MilkProductionResponse>>
    getMilkProductionByDate(
            @PathVariable LocalDate date) {

        return ResponseEntity.ok(
                milkProductionService
                        .getMilkProductionByDate(date)
        );
    }

    // =========================================================
    // GET MILK PRODUCTION BETWEEN DATES
    // =========================================================

    @GetMapping("/range")
    public ResponseEntity<List<MilkProductionResponse>>
    getMilkProductionBetweenDates(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                milkProductionService
                        .getMilkProductionBetweenDates(
                                startDate,
                                endDate
                        )
        );
    }

    // =========================================================
    // TODAY'S TOTAL MILK
    // =========================================================

    @GetMapping("/summary/today")
    public ResponseEntity<Double> getTodayTotalMilk() {

        return ResponseEntity.ok(
                milkProductionService.getTodayTotalMilk()
        );
    }

    // =========================================================
    // TOTAL MILK BETWEEN DATES
    // =========================================================

    @GetMapping("/summary")
    public ResponseEntity<Double> getTotalMilkBetweenDates(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                milkProductionService
                        .getTotalMilkBetweenDates(
                                startDate,
                                endDate
                        )
        );
    }

    // =========================================================
// PRODUCTION GRAPH
// =========================================================

    @GetMapping("/graph")
    public ResponseEntity<List<MilkProductionGraphResponse>>
    getProductionGraph(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                milkProductionService.getProductionGraph(
                        startDate,
                        endDate
                )
        );
    }
}