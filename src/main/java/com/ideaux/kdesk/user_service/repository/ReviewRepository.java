package com.ideaux.kdesk.user_service.repository;

import com.ideaux.kdesk.user_service.entity.ReviewEntity;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, UUID>, JpaSpecificationExecutor<ReviewEntity> {
  boolean existsByUserIdAndProviderId(@NotNull(message = "User ID cannot be null") UUID userId,
                                      @NotNull(message = "Provider ID cannot be null") UUID providerId);

  List<ReviewEntity> findByProviderId(@NotNull(message = "Provider ID cannot be null") UUID providerId);

  List<ReviewEntity> findByUserId(@NotNull(message = "User ID cannot be null") UUID userId);
}