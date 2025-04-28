package com.ideaux.kdesk.user_service.repository;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.entity.UserEntity;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID>, JpaSpecificationExecutor<UserEntity> {

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByPhoneNumberAndRole(String phoneNumber,UserRole role);

    // Count active users by role
    @Query("SELECT COUNT(u) FROM UserEntity u WHERE u.role = :role AND u.isActive = true")
    Long countActiveUsersByRole(@Param("role") UserRole role);

    // Count users registered in a specific date range by role
    @Query("SELECT COUNT(u) FROM UserEntity u WHERE u.role = :role AND u.createdAt >= :startDate AND u.createdAt < :endDate AND u.isActive = true")
    Long countUsersByRoleAndRegistrationPeriod(
            @Param("role") UserRole role,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

}