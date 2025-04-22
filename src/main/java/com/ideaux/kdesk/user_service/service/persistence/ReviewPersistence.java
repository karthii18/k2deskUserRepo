package com.ideaux.kdesk.user_service.service.persistence;

import com.ideaux.kdesk.user_service.entity.ReviewEntity;
import com.ideaux.kdesk.user_service.exception.DuplicateRecordException;
import com.ideaux.kdesk.user_service.exception.RecordNotFoundException;
import com.ideaux.kdesk.user_service.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.ideaux.kdesk.user_service.constants.ErrorMessages.REVIEW_EXIST;
import static com.ideaux.kdesk.user_service.constants.ErrorMessages.REVIEW_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class ReviewPersistence {
    private final ReviewRepository repository;

    public ReviewEntity save(ReviewEntity review) {
        if(repository.existsByUserIdAndProviderId(review.getUserId(),review.getProviderId())) {
            throw new DuplicateRecordException(REVIEW_EXIST);
        }
        return repository.save(review);
    }

    public ReviewEntity findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(()->new RecordNotFoundException(REVIEW_NOT_FOUND));
    }
    public List<ReviewEntity> findAllByProviderId(UUID providerId) {
        return repository.findByProviderId(providerId);
    }

    public List<ReviewEntity> findAllByUserId(UUID userId) {
        return repository.findByUserId(userId);
    }
    public List<ReviewEntity> findAll() {
        return repository.findAll();
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
