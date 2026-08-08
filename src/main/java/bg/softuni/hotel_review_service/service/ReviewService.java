package bg.softuni.hotel_review_service.service;

import bg.softuni.hotel_review_service.dto.ReviewCreateRequest;
import bg.softuni.hotel_review_service.dto.ReviewDto;
import bg.softuni.hotel_review_service.entity.Review;
import bg.softuni.hotel_review_service.exception.InvalidReviewDataException;
import bg.softuni.hotel_review_service.exception.ReviewNotFoundException;
import bg.softuni.hotel_review_service.mapper.ReviewMapper;
import bg.softuni.hotel_review_service.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewDto createReview(ReviewCreateRequest reviewCreateRequest) {
        validateReviewRequest(reviewCreateRequest);
        Review review = ReviewMapper.toReviewEntity(reviewCreateRequest);
        Review savedReview = reviewRepository.save(review);
        log.info("Review created successfully. Review ID: {}, Reviewer: {}, Rating: {}",
                savedReview.getId(),
                savedReview.getReviewerName(),
                savedReview.getRating());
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
                .orElseThrow(() -> {
                    log.warn("Review deletion failed because review {} was not found", reviewId);

                    return new ReviewNotFoundException("Review with ID " + reviewId + " was not found.");
                });
        reviewRepository.delete(review);
        log.info("Review deleted successfully. Review ID: {}", reviewId);
    }

    private void validateReviewRequest(
            ReviewCreateRequest reviewCreateRequest) {

        if (reviewCreateRequest == null) {
            log.warn("Review creation rejected because review data is missing");
            throw new InvalidReviewDataException("Review data must be provided.");
        }

        if (reviewCreateRequest.getReviewerName() == null || reviewCreateRequest.getReviewerName().isBlank()) {
            log.warn("Review creation rejected because reviewer name is missing");
            throw new InvalidReviewDataException("Reviewer name is required.");
        }

        String reviewerName = reviewCreateRequest.getReviewerName().trim();

        if (reviewerName.length() < 2 || reviewerName.length() > 50) {
            log.warn("Review creation rejected because reviewer name length is invalid");
            throw new InvalidReviewDataException("Reviewer name must be between 2 and 50 characters.");
        }

        if (reviewCreateRequest.getRating() == null
                || reviewCreateRequest.getRating() < 1
                || reviewCreateRequest.getRating() > 5) {
            log.warn("Review creation rejected because rating is invalid: {}", reviewCreateRequest.getRating());
            throw new InvalidReviewDataException("Rating must be between 1 and 5.");
        }

        if (reviewCreateRequest.getComment() == null || reviewCreateRequest.getComment().isBlank()) {
            log.warn("Review creation rejected because comment is missing");
            throw new InvalidReviewDataException("Comment is required.");
        }

        String comment = reviewCreateRequest.getComment().trim();
        if (comment.length() < 5 || comment.length() > 1000) {
            log.warn("Review creation rejected because comment length is invalid");
            throw new InvalidReviewDataException("Comment must be between 5 and 1000 characters.");
        }
    }
}