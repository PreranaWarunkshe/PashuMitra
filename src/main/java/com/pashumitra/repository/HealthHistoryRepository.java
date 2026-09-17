package com.pashumitra.repository;

import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.HealthHistoryEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HealthHistoryRepository extends JpaRepository<HealthHistoryEntity, Long> {

    List<HealthHistoryEntity> findByAnimal(AnimalEntity animal);

    List<HealthHistoryEntity> findByAnimalFarmer(UserEntity farmer);

}
