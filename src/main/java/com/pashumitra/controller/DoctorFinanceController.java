package com.pashumitra.controller;
import com.pashumitra.dto.DoctorFinanceAnalyticsResponse;
import com.pashumitra.dto.DoctorFinanceRequest;
import com.pashumitra.dto.DoctorFinanceResponse;
import com.pashumitra.dto.DoctorFinanceSummaryResponse;
import com.pashumitra.entity.PaymentStatus;
import com.pashumitra.service.DoctorFinanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/doctor/finance")
@RequiredArgsConstructor
public class DoctorFinanceController {

    private final DoctorFinanceService doctorFinanceService;

    // =========================================================
    // CREATE FINANCE RECORD
    // =========================================================

    @PostMapping
    public ResponseEntity<DoctorFinanceResponse> createFinance(
            @Valid @RequestBody DoctorFinanceRequest request
    ) {

        DoctorFinanceResponse response =
                doctorFinanceService.createFinance(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // =========================================================
    // GET ALL MY FINANCE RECORDS
    // =========================================================

    @GetMapping
    public ResponseEntity<List<DoctorFinanceResponse>> getMyFinance() {

        return ResponseEntity.ok(
                doctorFinanceService.getMyFinance()
        );
    }

    // =========================================================
    // GET FINANCE BY ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<DoctorFinanceResponse> getFinanceById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                doctorFinanceService.getFinanceById(id)
        );
    }

    // =========================================================
    // UPDATE FINANCE
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<DoctorFinanceResponse> updateFinance(
            @PathVariable Long id,
            @Valid @RequestBody DoctorFinanceRequest request
    ) {

        return ResponseEntity.ok(
                doctorFinanceService.updateFinance(id, request)
        );
    }
    // =========================================================
// DELETE FINANCE
// =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFinance(
            @PathVariable Long id
    ) {

        doctorFinanceService.deleteFinance(id);

        return ResponseEntity.noContent().build();
    }

    // =========================================================
    // UPDATE PAYMENT STATUS
    // =========================================================

    @PatchMapping("/{id}/payment-status")
    public ResponseEntity<DoctorFinanceResponse> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status
    ) {

        return ResponseEntity.ok(
                doctorFinanceService.updatePaymentStatus(
                        id,
                        status
                )
        );
    }

    // =========================================================
    // FINANCE SUMMARY
    // =========================================================

    @GetMapping("/summary")
    public ResponseEntity<DoctorFinanceSummaryResponse> getFinanceSummary() {

        return ResponseEntity.ok(
                doctorFinanceService.getFinanceSummary()
        );
    }

    // =========================================================
    // PAYMENT HISTORY
    // =========================================================

    @GetMapping("/history")
    public ResponseEntity<List<DoctorFinanceResponse>> getPaymentHistory(
            @RequestParam(required = false) PaymentStatus status,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate
    ) {

        return ResponseEntity.ok(
                doctorFinanceService.getPaymentHistory(
                        status,
                        startDate,
                        endDate
                )
        );
    }

    // =========================================================
    // ANALYTICS
    // =========================================================

    @GetMapping("/analytics")
    public ResponseEntity<DoctorFinanceAnalyticsResponse> getAnalytics(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate
    ) {

        return ResponseEntity.ok(
                doctorFinanceService.getAnalytics(
                        startDate,
                        endDate
                )
        );
    }
}