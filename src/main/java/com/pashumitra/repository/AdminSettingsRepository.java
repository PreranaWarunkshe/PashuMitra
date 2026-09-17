package com.pashumitra.repository;
import com.pashumitra.entity.AdminSettingsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminSettingsRepository
        extends JpaRepository<AdminSettingsEntity, Long> {
}