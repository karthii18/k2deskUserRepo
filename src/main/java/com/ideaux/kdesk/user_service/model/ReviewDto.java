package com.ideaux.kdesk.user_service.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

/**
 * DTO for {@link com.ideaux.kdesk.user_service.entity.ReviewEntity}
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDto {
    private UUID reviewId;
    @NotNull(message = "User ID cannot be null")
    private UUID userId;
    @NotNull(message = "Provider ID cannot be null")
    private UUID providerId;
    @NotBlank(message = "Review content cannot be blank")
    private String review;
    @NotNull(message = "Rating cannot be null")
    @Min(message = "Rating must be at least 1", value = 1)
    @Max(message = "Rating must not exceed 5", value = 5)
    private Integer rating;
}