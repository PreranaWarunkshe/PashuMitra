package com.pashumitra.repository;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.entity.VaccinationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VaccinationRepository extends JpaRepository<VaccinationEntity, Long> {

    List<VaccinationEntity> findByFarmer(UserEntity farmer);

    List<VaccinationEntity> findByAnimal(AnimalEntity animal);

    long countByFarmer(UserEntity farmer);
}