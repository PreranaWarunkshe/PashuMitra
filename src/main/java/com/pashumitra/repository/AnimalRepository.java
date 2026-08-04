
package com.pashumitra.repository;

import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnimalRepository extends JpaRepository<AnimalEntity, Long> {

    List<AnimalEntity> findByFarmer(UserEntity farmer);
    Optional<AnimalEntity> findByIdAndFarmer(Long id, UserEntity farmer);
    boolean existsByTagNumber(String tagNumber);
    Optional<AnimalEntity> findByTagNumber(String tagNumber);
    List<AnimalEntity> findByAnimalType(String animalType);
    List<AnimalEntity> findByBreed(String breed);
    List<AnimalEntity> findByHealthStatus(String healthStatus);
    long countByFarmer(UserEntity farmer);

}