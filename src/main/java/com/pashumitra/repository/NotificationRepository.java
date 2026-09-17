
package com.pashumitra.repository;

import com.pashumitra.entity.NotificationEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository
        extends JpaRepository<NotificationEntity, Long> {

    // Get all active notifications of a user
    List<NotificationEntity> findByUserAndDeletedFalseOrderByCreatedAtDesc(
            UserEntity user
    );

    // Get unread active notifications of a user
    List<NotificationEntity> findByUserAndIsReadFalseAndDeletedFalseOrderByCreatedAtDesc(
            UserEntity user
    );
}

