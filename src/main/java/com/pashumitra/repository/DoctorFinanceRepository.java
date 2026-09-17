package com.pashumitra.repository;

import com.pashumitra.entity.DoctorFinanceEntity;
import com.pashumitra.entity.PaymentStatus;
import com.pashumitra.entity.ServiceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DoctorFinanceRepository
        extends JpaRepository<DoctorFinanceEntity, Long> {

    // All finance records of a doctor
    List<DoctorFinanceEntity> findByDoctor_IdOrderByTransactionDateDesc(
            Long doctorId
    );

    // Single finance record belonging to doctor
    Optional<DoctorFinanceEntity> findByIdAndDoctor_Id(
            Long id,
            Long doctorId
    );

    // Filter by payment status
    List<DoctorFinanceEntity> findByDoctor_IdAndPaymentStatusOrderByTransactionDateDesc(
            Long doctorId,
            PaymentStatus paymentStatus
    );

    // Filter by service type
    List<DoctorFinanceEntity> findByDoctor_IdAndServiceTypeOrderByTransactionDateDesc(
            Long doctorId,
            ServiceType serviceType
    );

    // Records between two dates
    List<DoctorFinanceEntity>
    findByDoctor_IdAndTransactionDateBetweenOrderByTransactionDateDesc(
            Long doctorId,
            LocalDate startDate,
            LocalDate endDate
    );

    // Today's earnings
    @Query("""
        SELECT COALESCE(SUM(f.amount), 0)
        FROM DoctorFinanceEntity f
        WHERE f.doctor.id = :doctorId
        AND f.transactionDate = :date
        AND f.paymentStatus = :status
    """)
    BigDecimal calculateEarningsByDate(
            @Param("doctorId") Long doctorId,
            @Param("date") LocalDate date,
            @Param("status") PaymentStatus status
    );

    // Monthly earnings
    @Query("""
        SELECT COALESCE(SUM(f.amount), 0)
        FROM DoctorFinanceEntity f
        WHERE f.doctor.id = :doctorId
        AND f.transactionDate BETWEEN :startDate AND :endDate
        AND f.paymentStatus = :status
    """)
    BigDecimal calculateEarningsBetweenDates(
            @Param("doctorId") Long doctorId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("status") PaymentStatus status
    );

    // Pending amount
    @Query("""
        SELECT COALESCE(SUM(f.amount), 0)
        FROM DoctorFinanceEntity f
        WHERE f.doctor.id = :doctorId
        AND f.paymentStatus = :status
    """)
    BigDecimal calculateAmountByStatus(
            @Param("doctorId") Long doctorId,
            @Param("status") PaymentStatus status
    );

    // Count consultations/services
    @Query("""
        SELECT COUNT(f)
        FROM DoctorFinanceEntity f
        WHERE f.doctor.id = :doctorId
        AND f.transactionDate BETWEEN :startDate AND :endDate
    """)
    long countServicesBetweenDates(
            @Param("doctorId") Long doctorId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    // Service-wise earnings
    @Query("""
        SELECT COALESCE(SUM(f.amount), 0)
        FROM DoctorFinanceEntity f
        WHERE f.doctor.id = :doctorId
        AND f.serviceType = :serviceType
        AND f.paymentStatus = :status
    """)
    BigDecimal calculateServiceEarnings(
            @Param("doctorId") Long doctorId,
            @Param("serviceType") ServiceType serviceType,
            @Param("status") PaymentStatus status
    );

    // Recent transactions
    List<DoctorFinanceEntity>
    findTop10ByDoctor_IdOrderByCreatedAtDesc(Long doctorId);
}