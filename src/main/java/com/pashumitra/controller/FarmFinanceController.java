package com.pashumitra.controller;

import com.pashumitra.dto.FarmFinanceRequest;
import com.pashumitra.dto.FarmFinanceResponse;
import com.pashumitra.dto.FinanceSummaryResponse;
import com.pashumitra.entity.TransactionType;
import com.pashumitra.service.FarmFinanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/farmer/finance")
@RequiredArgsConstructor
public class FarmFinanceController {

    private final FarmFinanceService farmFinanceService;

    // =========================================================
    // CREATE INCOME / EXPENSE
    // =========================================================

    @PostMapping
    public ResponseEntity<FarmFinanceResponse> createTransaction(
            @Valid @RequestBody FarmFinanceRequest request) {

        FarmFinanceResponse response =
                farmFinanceService.createTransaction(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // =========================================================
    // GET ALL TRANSACTIONS
    // =========================================================

    @GetMapping
    public ResponseEntity<List<FarmFinanceResponse>> getAllTransactions() {

        return ResponseEntity.ok(
                farmFinanceService.getAllTransactions()
        );
    }

    // =========================================================
    // GET INCOME / EXPENSE BY TYPE
    // =========================================================

    @GetMapping("/type/{transactionType}")
    public ResponseEntity<List<FarmFinanceResponse>> getByType(
            @PathVariable TransactionType transactionType) {

        return ResponseEntity.ok(
                farmFinanceService
                        .getTransactionsByType(transactionType)
        );
    }

    // =========================================================
    // GET TRANSACTIONS BY DATE RANGE
    // =========================================================

    @GetMapping("/date-range")
    public ResponseEntity<List<FarmFinanceResponse>> getByDateRange(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                farmFinanceService
                        .getTransactionsByDateRange(
                                startDate,
                                endDate
                        )
        );
    }

    // =========================================================
    // GET SINGLE TRANSACTION
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<FarmFinanceResponse> getTransactionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                farmFinanceService
                        .getTransactionById(id)
        );
    }

    // =========================================================
    // UPDATE TRANSACTION
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<FarmFinanceResponse> updateTransaction(
            @PathVariable Long id,
            @Valid @RequestBody FarmFinanceRequest request) {

        return ResponseEntity.ok(
                farmFinanceService
                        .updateTransaction(id, request)
        );
    }

    // =========================================================
    // DELETE TRANSACTION
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Long id) {

        farmFinanceService.deleteTransaction(id);

        return ResponseEntity.noContent().build();
    }

    // =========================================================
    // FINANCE SUMMARY
    // =========================================================

    @GetMapping("/summary")
    public ResponseEntity<FinanceSummaryResponse> getFinanceSummary(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return ResponseEntity.ok(
                farmFinanceService.getFinanceSummary(
                        startDate,
                        endDate
                )
        );
    }
}