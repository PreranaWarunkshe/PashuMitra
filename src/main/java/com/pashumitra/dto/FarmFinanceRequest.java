package com.pashumitra.dto;


import com.pashumitra.entity.FinanceCategory;
import com.pashumitra.entity.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmFinanceRequest {

    @NotNull(message = "Transaction type is required")
    private TransactionType transactionType;

    @NotNull(message = "Category is required")
    private FinanceCategory category;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    // Mainly for milk sale
    @DecimalMin(value = "0.01", message = "Quantity must be greater than 0")
    private BigDecimal quantity;

    // Mainly for milk sale
    @DecimalMin(value = "0.01", message = "Rate must be greater than 0")
    private BigDecimal rate;

    @NotNull(message = "Transaction date is required")
    private LocalDate transactionDate;

    // Optional - only required when transaction is related to a particular animal
    private Long animalId;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
}