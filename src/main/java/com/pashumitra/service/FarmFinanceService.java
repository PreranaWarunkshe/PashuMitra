package com.pashumitra.service;



import com.pashumitra.dto.FarmFinanceRequest;
import com.pashumitra.dto.FarmFinanceResponse;
import com.pashumitra.dto.FinanceSummaryResponse;
import com.pashumitra.entity.TransactionType;

import java.time.LocalDate;
import java.util.List;

public interface FarmFinanceService {

    // Add Income / Expense
    FarmFinanceResponse createTransaction(FarmFinanceRequest request);

    // Get all transactions
    List<FarmFinanceResponse> getAllTransactions();

    // Get transactions by type
    List<FarmFinanceResponse> getTransactionsByType(
            TransactionType transactionType
    );

    // Get transactions between dates
    List<FarmFinanceResponse> getTransactionsByDateRange(
            LocalDate startDate,
            LocalDate endDate
    );

    // Get single transaction
    FarmFinanceResponse getTransactionById(Long id);

    // Update transaction
    FarmFinanceResponse updateTransaction(
            Long id,
            FarmFinanceRequest request
    );

    // Delete transaction
    void deleteTransaction(Long id);

    // Finance summary
    FinanceSummaryResponse getFinanceSummary(
            LocalDate startDate,
            LocalDate endDate
    );
}