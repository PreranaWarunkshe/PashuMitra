
package com.pashumitra.repository;

import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {


    Optional<UserEntity> findByEmail(String email);


    Optional<UserEntity> findByMobile(String mobile);


    boolean existsByEmail(String email);


    boolean existsByMobile(String mobile);


    UserEntity findByEmailAndPassword(String email, String password);


    UserEntity findByMobileAndPassword(String mobile, String password);


    List<UserEntity> findByDeletedFalse();


    Optional<UserEntity> findByIdAndDeletedFalse(Long id);
    Optional<UserEntity> findByKeycloakId(String keycloakId);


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