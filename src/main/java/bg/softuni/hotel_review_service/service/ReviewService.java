package bg.softuni.hotel_review_service.service;


import bg.softuni.hotel_review_service.dto.ReviewCreateRequest;
import bg.softuni.hotel_review_service.dto.ReviewDto;
import bg.softuni.hotel_review_service.entity.Review;
import bg.softuni.hotel_review_service.exception.InvalidReviewDataException;
import bg.softuni.hotel_review_service.exception.ReviewNotFoundException;
import bg.softuni.hotel_review_service.mapper.ReviewMapper;
import bg.softuni.hotel_review_service.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewDto createReview(ReviewCreateRequest reviewCreateRequest) {
        validateReviewRequest(reviewCreateRequest);
        Review review = ReviewMapper.toReviewEntity(reviewCreateRequest);
        Review savedReview = reviewRepository.save(review);
        return ReviewMapper.toReviewDto(savedReview);
    }

    public List<ReviewDto> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream()
                .map(ReviewMapper::toReviewDto)
                .collect(Collectors.toList());
    }

    public void deleteReview(UUID reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ReviewNotFoundException(
                        "Review with ID " + reviewId + " was not found."));
        reviewRepository.delete(review);
    }

    private void validateReviewRequest(
            ReviewCreateRequest reviewCreateRequest) {

        if (reviewCreateRequest == null) {
            throw new InvalidReviewDataException("Review data must be provided.");
        }

        if (reviewCreateRequest.getReviewerName() == null || reviewCreateRequest.getReviewerName().isBlank()) {
            throw new InvalidReviewDataException("Reviewer name is required.");
        }

        String reviewerName = reviewCreateRequest.getReviewerName().trim();

        if (reviewerName.length() < 2 || reviewerName.length() > 50) {
            throw new InvalidReviewDataException("Reviewer name must be between 2 and 50 characters.");
        }

        if (reviewCreateRequest.getRating() == null
                || reviewCreateRequest.getRating() < 1
                || reviewCreateRequest.getRating() > 5) {
            throw new InvalidReviewDataException("Rating must be between 1 and 5.");
        }

        if (reviewCreateRequest.getComment() == null
                || reviewCreateRequest.getComment().isBlank()) {
            throw new InvalidReviewDataException("Comment is required.");
        }

        String comment = reviewCreateRequest.getComment().trim();

        if (comment.length() < 5 || comment.length() > 1000) {
            throw new InvalidReviewDataException("Comment must be between 5 and 1000 characters.");
        }
    }

}
