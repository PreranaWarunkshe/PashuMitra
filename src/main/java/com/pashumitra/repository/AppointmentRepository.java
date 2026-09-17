//package com.pashumitra.repository;
//import com.pashumitra.entity.AppointmentEntity;
//import com.pashumitra.entity.AppointmentStatus;
//import com.pashumitra.entity.AnimalEntity;
//import com.pashumitra.entity.UserEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Repository
//public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
//
//    List<AppointmentEntity> findByFarmer(UserEntity farmer);
//
//    List<AppointmentEntity> findByDoctor(UserEntity doctor);
//
//    List<AppointmentEntity> findByAnimal(AnimalEntity animal);
//
//    List<AppointmentEntity> findByStatus(AppointmentStatus status);
//
//    List<AppointmentEntity> findByAppointmentDate(LocalDate appointmentDate);
//
//    long countByFarmer(UserEntity farmer);
//
//    long countByFarmerAndStatus(UserEntity farmer, AppointmentStatus status);
//
//    List<AppointmentEntity> findByFarmerAndStatus(UserEntity farmer, AppointmentStatus status);
//}




package com.pashumitra.repository;

import com.pashumitra.entity.AnimalEntity;
import com.pashumitra.entity.AppointmentEntity;
import com.pashumitra.entity.AppointmentStatus;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {

    // =========================
    // FARMER
    // =========================

    // All appointments booked by farmer
    List<AppointmentEntity> findByFarmer(UserEntity farmer);
    long countByStatus(AppointmentStatus status);

    // Farmer appointments by status
    List<AppointmentEntity> findByFarmerAndStatus(
            UserEntity farmer,
            AppointmentStatus status
    );

    // Farmer appointment count
    long countByFarmer(UserEntity farmer);

    // Farmer appointment count by status
    long countByFarmerAndStatus(
            UserEntity farmer,
            AppointmentStatus status
    );


    // =========================
    // DOCTOR
    // =========================

    // All appointments assigned to doctor
    List<AppointmentEntity> findByDoctor(UserEntity doctor);

    // Doctor appointments by status
    List<AppointmentEntity> findByDoctorAndStatus(
            UserEntity doctor,
            AppointmentStatus status
    );

    // Doctor appointment count
    long countByDoctor(UserEntity doctor);

    // Doctor appointment count by status
    long countByDoctorAndStatus(
            UserEntity doctor,
            AppointmentStatus status
    );


    // =========================
    // ANIMAL
    // =========================

    // All appointments of an animal
    List<AppointmentEntity> findByAnimal(AnimalEntity animal);


    // =========================
    // COMMON
    // =========================

    // Appointments by status
    List<AppointmentEntity> findByStatus(
            AppointmentStatus status
    );

    // Appointments by date
    List<AppointmentEntity> findByAppointmentDate(
            LocalDate appointmentDate
    );
}