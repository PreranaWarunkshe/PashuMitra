package com.pashumitra.repository;
import com.pashumitra.entity.FarmFinanceEntity;
import com.pashumitra.entity.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface FarmFinanceRepository extends JpaRepository<FarmFinanceEntity, Long> {

    // Get all transactions of a particular farmer
    List<FarmFinanceEntity> findByFarmer_IdOrderByTransactionDateDesc(Long farmerId);

    // Get transactions by farmer and type
    List<FarmFinanceEntity> findByFarmer_IdAndTransactionTypeOrderByTransactionDateDesc(
            Long farmerId,
            TransactionType transactionType
    );

    // Get transactions within a date range
    List<FarmFinanceEntity> findByFarmer_IdAndTransactionDateBetweenOrderByTransactionDateDesc(
            Long farmerId,
            LocalDate startDate,
            LocalDate endDate
    );

    // Calculate total income
    @Query("""
            SELECT COALESCE(SUM(f.amount), 0)
            FROM FarmFinanceEntity f
            WHERE f.farmer.id = :farmerId
              AND f.transactionType = :type
            """)
    BigDecimal getTotalAmount(
            @Param("farmerId") Long farmerId,
            @Param("type") TransactionType type
    );

    // Calculate amount between dates
    @Query("""
            SELECT COALESCE(SUM(f.amount), 0)
            FROM FarmFinanceEntity f
            WHERE f.farmer.id = :farmerId
              AND f.transactionType = :type
              AND f.transactionDate BETWEEN :startDate AND :endDate
            """)
    BigDecimal getTotalAmountBetweenDates(
            @Param("farmerId") Long farmerId,
            @Param("type") TransactionType type,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}