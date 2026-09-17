package com.pashumitra.dto;
import com.pashumitra.entity.FinanceCategory;
import com.pashumitra.entity.TransactionType;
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
public class FarmFinanceResponse {

    private Long id;

    private TransactionType transactionType;

    private FinanceCategory category;

    private BigDecimal amount;

    private BigDecimal quantity;

    private BigDecimal rate;

    private LocalDate transactionDate;

    private Long animalId;

    private String animalName;

    private String description;
}