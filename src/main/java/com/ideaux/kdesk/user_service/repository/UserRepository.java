package com.ideaux.kdesk.user_service.repository;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.entity.UserEntity;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID>, JpaSpecificationExecutor<UserEntity> {

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByPhoneNumberAndRole(String phoneNumber,UserRole role);
}