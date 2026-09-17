package com.pashumitra.repository;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.ReportEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<ReportEntity, Long> {

    // Get reports by animal
    List<ReportEntity> findByAnimal(AnimalEntity animal);


    // Get all reports of farmer through animal relationship
    List<ReportEntity> findByAnimalFarmer(UserEntity farmer);

}
