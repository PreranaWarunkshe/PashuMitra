package com.pashumitra.repository;
import com.pashumitra.entity.DoctorProfileEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface DoctorProfileRepository
        extends JpaRepository<DoctorProfileEntity, Long> {

    // Find doctor profile using UserEntity
    Optional<DoctorProfileEntity> findByDoctor(UserEntity doctor);

    // Find doctor profile using UserEntity Long id
    Optional<DoctorProfileEntity> findByDoctorId(Long doctorId);

    // Find doctor profile using UUID userId
    Optional<DoctorProfileEntity> findByDoctorUserId(UUID userId);

    // Check whether doctor profile already exists
    boolean existsByDoctor(UserEntity doctor);

    // Delete doctor profile using doctor
    void deleteByDoctor(UserEntity doctor);
}