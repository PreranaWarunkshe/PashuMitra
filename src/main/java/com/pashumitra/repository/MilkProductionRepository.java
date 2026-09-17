package com.pashumitra.repository;

import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.MilkProductionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MilkProductionRepository
        extends JpaRepository<MilkProductionEntity, Long> {

    Optional<MilkProductionEntity> findByAnimalAndProductionDate(
            AnimalEntity animal,
            LocalDate productionDate
    );

    List<MilkProductionEntity> findByAnimalOrderByProductionDateDesc(
            AnimalEntity animal
    );

    List<MilkProductionEntity>
    findByProductionDateBetweenOrderByProductionDateAsc(
            LocalDate startDate,
            LocalDate endDate
    );

    List<MilkProductionEntity> findByProductionDate(
            LocalDate productionDate
    );

    boolean existsByAnimalAndProductionDate(
            AnimalEntity animal,
            LocalDate productionDate
    );
}