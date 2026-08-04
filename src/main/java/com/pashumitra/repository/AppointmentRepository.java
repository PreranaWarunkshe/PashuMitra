package com.pashumitra.repository;
import com.pashumitra.entity.AppointmentEntity;
import com.pashumitra.entity.AppointmentStatus;
import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {

    List<AppointmentEntity> findByFarmer(UserEntity farmer);

    List<AppointmentEntity> findByDoctor(UserEntity doctor);

    List<AppointmentEntity> findByAnimal(AnimalEntity animal);

    List<AppointmentEntity> findByStatus(AppointmentStatus status);

    List<AppointmentEntity> findByAppointmentDate(LocalDate appointmentDate);

    long countByFarmer(UserEntity farmer);

    long countByFarmerAndStatus(UserEntity farmer, AppointmentStatus status);

    List<AppointmentEntity> findByFarmerAndStatus(UserEntity farmer, AppointmentStatus status);
}