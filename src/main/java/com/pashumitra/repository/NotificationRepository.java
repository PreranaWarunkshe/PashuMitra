package com.pashumitra.repository;
import com.pashumitra.entity.NotificationEntity;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<NotificationEntity, Long> {

    // Get all notifications of a user
    List<NotificationEntity> findByUser(UserEntity user);

    // Get unread notifications of a user (Optional)
    List<NotificationEntity> findByUserAndIsReadFalse(UserEntity user);

}