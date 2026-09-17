package com.pashumitra.service.impl;

import com.pashumitra.dto.FarmFinanceRequest;
import com.pashumitra.dto.FarmFinanceResponse;
import com.pashumitra.dto.FinanceSummaryResponse;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.FarmFinanceEntity;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.entity.TransactionType;
import com.pashumitra.repository.AnimalRepository;
import com.pashumitra.repository.FarmFinanceRepository;
import com.pashumitra.repository.UserRepository;
import com.pashumitra.service.FarmFinanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FarmFinanceServiceImpl implements FarmFinanceService {

    private final FarmFinanceRepository farmFinanceRepository;
    private final UserRepository userRepository;
    private final AnimalRepository animalRepository;

    @Override
    public FarmFinanceResponse createTransaction(
            FarmFinanceRequest request) {

        UserEntity farmer = getCurrentFarmer();

        validateTransaction(request);

        FarmFinanceEntity entity = new FarmFinanceEntity();

        entity.setFarmer(farmer);
        entity.setTransactionType(request.getTransactionType());
        entity.setCategory(request.getCategory());
        entity.setAmount(request.getAmount());
        entity.setQuantity(request.getQuantity());
        entity.setRate(request.getRate());
        entity.setTransactionDate(request.getTransactionDate());
        entity.setDescription(request.getDescription());

        // Animal is optional
        if (request.getAnimalId() != null) {
            AnimalEntity animal = getFarmerAnimal(request.getAnimalId(), farmer.getId());
            entity.setAnimal(animal);
        }
        FarmFinanceEntity saved = farmFinanceRepository.save(entity);
        return mapToResponse(saved);
    }
    @Override
    @Transactional(readOnly = true)
    public List<FarmFinanceResponse> getAllTransactions() {
        UserEntity farmer = getCurrentFarmer();
        return farmFinanceRepository
                .findByFarmer_IdOrderByTransactionDateDesc(farmer.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public List<FarmFinanceResponse> getTransactionsByType(
            TransactionType transactionType) {
        UserEntity farmer = getCurrentFarmer();
        return farmFinanceRepository
                .findByFarmer_IdAndTransactionTypeOrderByTransactionDateDesc(farmer.getId(), transactionType)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public List<FarmFinanceResponse> getTransactionsByDateRange(LocalDate startDate, LocalDate endDate) {
        UserEntity farmer = getCurrentFarmer();
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException(
                    "Start date and end date are required"
            );
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException(
                    "Start date cannot be after end date"
            );
        }
        return farmFinanceRepository
                .findByFarmer_IdAndTransactionDateBetweenOrderByTransactionDateDesc(farmer.getId(), startDate, endDate )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public FarmFinanceResponse getTransactionById(Long id) {
        UserEntity farmer = getCurrentFarmer();
        FarmFinanceEntity entity = farmFinanceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Finance transaction not found"
                                )
                        );

        // Security check
        if (!entity.getFarmer().getId().equals(farmer.getId())) {
            throw new RuntimeException(
                    "You are not authorized to access this transaction"
            );
        }

        return mapToResponse(entity);
    }
    @Override
    public FarmFinanceResponse updateTransaction(
            Long id,
            FarmFinanceRequest request) {
        UserEntity farmer = getCurrentFarmer();
        FarmFinanceEntity entity = farmFinanceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Finance transaction not found"));
        // Security check
        if (!entity.getFarmer().getId().equals(farmer.getId())) {
            throw new RuntimeException("You are not authorized to update this transaction");
        }
        validateTransaction(request);

        entity.setTransactionType(request.getTransactionType());
        entity.setCategory(request.getCategory());
        entity.setAmount(request.getAmount());
        entity.setQuantity(request.getQuantity());
        entity.setRate(request.getRate());
        entity.setTransactionDate(request.getTransactionDate());
        entity.setDescription(request.getDescription());

        // Update animal
        if (request.getAnimalId() != null) {

            AnimalEntity animal = getFarmerAnimal(request.getAnimalId(), farmer.getId());

            entity.setAnimal(animal);

        } else {

            entity.setAnimal(null);
        }

        FarmFinanceEntity updated = farmFinanceRepository.save(entity);

        return mapToResponse(updated);
    }
    @Override
    public void deleteTransaction(Long id) {
        UserEntity farmer = getCurrentFarmer();
        FarmFinanceEntity entity = farmFinanceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Finance transaction not found"
                                )
                        );

        // Security check
        if (!entity.getFarmer().getId().equals(farmer.getId())) {
            throw new RuntimeException(
                    "You are not authorized to delete this transaction"
            );
        }

        farmFinanceRepository.delete(entity);
    }
    @Override
    @Transactional(readOnly = true)
    public FinanceSummaryResponse getFinanceSummary(LocalDate startDate, LocalDate endDate) {
        UserEntity farmer = getCurrentFarmer();
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are required");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date cannot be after end date");
        }

        BigDecimal totalIncome = farmFinanceRepository
                .getTotalAmountBetweenDates(farmer.getId(), TransactionType.INCOME, startDate, endDate);

        BigDecimal totalExpense = farmFinanceRepository
                .getTotalAmountBetweenDates(farmer.getId(), TransactionType.EXPENSE, startDate, endDate);

        BigDecimal netProfit = totalIncome.subtract(totalExpense);

        String period = startDate + " to " + endDate;

        return FinanceSummaryResponse.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .netProfit(netProfit)
                .period(period)
                .build();
    }
    private void validateTransaction(FarmFinanceRequest request) {
        if (request.getTransactionType() == null) {
            throw new IllegalArgumentException("Transaction type is required");
        }
        if (request.getCategory() == null) {
            throw new IllegalArgumentException("Category is required");
        }
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (request.getTransactionDate() == null) {
            throw new IllegalArgumentException("Transaction date is required");
        }
    }
    private UserEntity getCurrentFarmer() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {

            throw new RuntimeException("User is not authenticated");
        }

        String username = authentication.getName();

        /*
         * IMPORTANT:
         * authentication.getName() tumhare JWT mein
         * email/mobile/UUID mein se jo value stored hai
         * uske according repository method use karo.
         */

        return userRepository.findByEmail(username)
                .orElseThrow(() ->
                        new RuntimeException("Farmer not found"));
    }
    private AnimalEntity getFarmerAnimal(Long animalId, Long farmerId) {

        AnimalEntity animal = animalRepository.findById(animalId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Animal not found"
                                )
                        );

        if (Boolean.TRUE.equals(animal.getDeleted())) {
            throw new RuntimeException(
                    "Animal is deleted"
            );
        }

        if (!animal.getFarmer().getId().equals(farmerId)) {
            throw new RuntimeException(
                    "Animal does not belong to this farmer"
            );
        }

        return animal;
    }
    private FarmFinanceResponse mapToResponse(FarmFinanceEntity entity) {
        Long animalId = null;
        String animalName = null;

        if (entity.getAnimal() != null) {
            animalId = entity.getAnimal().getId();
            animalName = entity.getAnimal().getAnimalName();
        }
        return FarmFinanceResponse.builder()
                .id(entity.getId())
                .transactionType(entity.getTransactionType())
                .category(entity.getCategory())
                .amount(entity.getAmount())
                .quantity(entity.getQuantity())
                .rate(entity.getRate())
                .transactionDate(entity.getTransactionDate())
                .animalId(animalId)
                .animalName(animalName)
                .description(entity.getDescription())
                .build();
    }
}