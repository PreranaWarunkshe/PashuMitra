package com.pashumitra.repository;
import com.pashumitra.entity.AdminNotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminNotificationRepository
        extends JpaRepository<AdminNotificationEntity, Long> {

    List<AdminNotificationEntity> findByAdminIdOrderByCreatedAtDesc(Long adminId);

    List<AdminNotificationEntity> findByAdminIdAndReadFalseOrderByCreatedAtDesc(Long adminId);

    long countByAdminIdAndReadFalse(Long adminId);
}