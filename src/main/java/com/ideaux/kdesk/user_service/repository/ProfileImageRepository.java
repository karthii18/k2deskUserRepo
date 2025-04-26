package com.ideaux.kdesk.user_service.repository;

import com.ideaux.kdesk.user_service.entity.ProfileImageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProfileImageRepository extends JpaRepository<ProfileImageEntity, UUID> {
}
