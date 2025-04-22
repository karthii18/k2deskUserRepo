package com.ideaux.kdesk.user_service.service;

import com.ideaux.kdesk.user_service.entity.ReviewEntity;
import com.ideaux.kdesk.user_service.model.ReviewDto;
import com.ideaux.kdesk.user_service.service.persistence.ReviewPersistence;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewPersistence reviewPersistence;
    private final ModelMapper modelMapper;

    public ReviewDto create(ReviewDto reviewDto) {
        ReviewEntity reviewEntity = modelMapper.map(reviewDto, ReviewEntity.class);
        return modelMapper.map(reviewPersistence.save(reviewEntity), ReviewDto.class);
    }

    public List<ReviewDto> findAll() {
        return reviewPersistence.findAll()
                .stream()
                .map(entity->modelMapper.map(entity, ReviewDto.class))
                .collect(Collectors.toList());
    }
    public List<ReviewDto> findByUserId(UUID userId) {
        return reviewPersistence.findAllByUserId(userId)
                .stream()
                .map(entity->modelMapper.map(entity, ReviewDto.class))
                .collect(Collectors.toList());
    }
    public List<ReviewDto> findAllByProviderId(UUID providerId) {
        return reviewPersistence.findAllByProviderId(providerId)
                .stream()
                .map(entity->modelMapper.map(entity, ReviewDto.class))
                .collect(Collectors.toList());
    }

    public void deleteById(UUID id) {
        reviewPersistence.delete(id);
    }


}
