package com.ideaux.kdesk.user_service.controller;

import com.ideaux.kdesk.user_service.model.ReviewDto;
import com.ideaux.kdesk.user_service.service.ReviewService;
import com.ideaux.kdesk.user_service.service.persistence.ReviewPersistence;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/review")
public class ReviewController {
    private final ReviewService reviewService;

    @Operation(summary = "Create a new review",
            description = "Creates a new review with the provided user ID, provider ID, review text, and rating")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Review created successfully",
                    content = @Content(mediaType = "application/json",schema = @Schema(implementation = ReviewDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
            @ApiResponse(responseCode = "409",description = "duplicate", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewDto create(@RequestBody ReviewDto reviewDto) {
       return reviewService.create(reviewDto);
    }

    @Operation(summary = "get All By User",
            description = "get All reviews by a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success",
                    content = @Content(mediaType = "application/json",schema = @Schema(implementation = ReviewDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReviewDto> reviewByUser(@PathVariable("userId") UUID userId) {
        return reviewService.findByUserId(userId);
    }

    @Operation(summary = "get All for a  Provider",
            description = "get All reviews for a useProvider")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success",
                    content = @Content(mediaType = "application/json",schema = @Schema(implementation = ReviewDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/provider/{providerId}")
    @ResponseStatus(HttpStatus.OK)
    public List<ReviewDto> reviewForProvider(@PathVariable("providerId") UUID providerId) {
        return reviewService.findAllByProviderId(providerId);
    }

    @Operation(summary = "get All reviews",
            description = "get All reviews ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "success",
                    content = @Content(mediaType = "application/json",schema = @Schema(implementation = ReviewDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<ReviewDto> getAll() {
        return reviewService.findAll();
    }

    @Operation(summary = "delete a review",
            description = "delete a review")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204",description = "success",
                    content = @Content(mediaType = "application/json",schema = @Schema(implementation = ReviewDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
    })
    @DeleteMapping("/{reviewId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public String deleteReview(@PathVariable("reviewId") UUID reviewId) {
        reviewService.deleteById(reviewId);
        return "Review deleted successfully";
    }


}
