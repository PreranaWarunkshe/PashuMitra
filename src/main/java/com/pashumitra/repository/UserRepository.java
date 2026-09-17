package com.pashumitra.repository;

import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByMobile(String mobile);
    long countByRole(Role role);

    long countByRoleAndActiveTrue(Role role);

    @Query("""
            SELECT u
            FROM UserEntity u
            WHERE (u.email = :email OR u.mobile = :mobile)
              AND u.deleted = false
              AND u.active = true
            """)
    Optional<UserEntity> findByEmailOrMobile(
            @Param("email") String email,
            @Param("mobile") String mobile
    );

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    List<UserEntity> findByDeletedFalse();
    Optional<UserEntity> findByUserId(UUID userId);

    // Long primary key
    Optional<UserEntity> findByIdAndDeletedFalse(Long id);

    // UUID user_id
    Optional<UserEntity> findByUserIdAndDeletedFalse(UUID userId);


    long countByDeletedFalse();

    long countByRoleAndDeletedFalse(Role role);

    long countByRoleAndActiveTrueAndDeletedFalse(Role role);

    @Query("""
            SELECT u
            FROM UserEntity u
            WHERE (:fullName IS NULL OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :fullName, '%')))
              AND (:mobile IS NULL OR u.mobile = :mobile)
              AND (:email IS NULL OR u.email = :email)
              AND (:village IS NULL OR LOWER(u.village) = LOWER(:village))
              AND (:pincode IS NULL OR u.pincode = :pincode)
              AND (:state IS NULL OR LOWER(u.state) = LOWER(:state))
              AND (:role IS NULL OR u.role = :role)
              AND u.deleted = false
              AND u.active = true
            """)
    List<UserEntity> filterUsers(
            @Param("fullName") String fullName,
            @Param("mobile") String mobile,
            @Param("email") String email,
            @Param("village") String village,
            @Param("pincode") String pincode,
            @Param("state") String state,
            @Param("role") Role role
    );
}