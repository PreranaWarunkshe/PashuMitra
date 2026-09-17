package com.pashumitra.repository;
import com.pashumitra.entity.AdminUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUserEntity, Long> {

    Optional<AdminUserEntity> findByEmail(String email);

    Optional<AdminUserEntity> findByMobile(String mobile);

    Optional<AdminUserEntity> findByEmailOrMobile(String email, String mobile);

    Optional<AdminUserEntity> findByAdminId(UUID adminId);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    boolean existsByAdminId(UUID adminId);
}