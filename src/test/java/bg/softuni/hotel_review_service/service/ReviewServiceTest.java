package bg.softuni.hotel_review_service.service;

import bg.softuni.hotel_review_service.dto.ReviewCreateRequest;
import bg.softuni.hotel_review_service.dto.ReviewDto;
import bg.softuni.hotel_review_service.entity.Review;
import bg.softuni.hotel_review_service.exception.InvalidReviewDataException;
import bg.softuni.hotel_review_service.exception.ReviewNotFoundException;
import bg.softuni.hotel_review_service.repository.ReviewRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    @Mock
    private ReviewRepository reviewRepository;

    @InjectMocks
    private ReviewService reviewService;

    @Test
    void createReviewShouldCreateReviewWhenDataIsValid() {

        UUID reviewId = UUID.randomUUID();

        ReviewCreateRequest request = ReviewCreateRequest.builder()
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent stay.")
                .build();

        Review savedReview = Review.builder()
                .id(reviewId)
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent stay.")
                .createdOn(LocalDateTime.now())
                .build();

        when(reviewRepository.save(any(Review.class))).thenReturn(savedReview);
        ReviewDto result = reviewService.createReview(request);
        assertNotNull(result);
        assertEquals(reviewId, result.getId());
        assertEquals("Nikol", result.getReviewerName());
        assertEquals(5, result.getRating());
        assertEquals("Excellent stay.", result.getComment());
        verify(reviewRepository).save(any(Review.class));
    }

    @Test
    void createReviewShouldThrowExceptionWhenReviewerNameIsMissing() {

        ReviewCreateRequest request = ReviewCreateRequest.builder()
                .reviewerName("")
                .rating(5)
                .comment("Excellent stay.")
                .build();

        InvalidReviewDataException exception =
                assertThrows(InvalidReviewDataException.class, () -> reviewService.createReview(request));

        assertEquals("Reviewer name is required.", exception.getMessage());
        verifyNoInteractions(reviewRepository);
    }

    @Test
    void createReviewShouldThrowExceptionWhenRatingIsInvalid() {

        ReviewCreateRequest request = ReviewCreateRequest.builder()
                .reviewerName("Nikol")
                .rating(6)
                .comment("Excellent stay.")
                .build();

        assertThrows(InvalidReviewDataException.class, () -> reviewService.createReview(request));
        verifyNoInteractions(reviewRepository);
    }

    @Test
    void createReviewShouldThrowExceptionWhenCommentIsTooShort() {

        ReviewCreateRequest request = ReviewCreateRequest.builder().reviewerName("Nikol")
                .rating(5)
                .comment("Bad")
                .build();

        assertThrows(InvalidReviewDataException.class, () -> reviewService.createReview(request));
        verifyNoInteractions(reviewRepository);
    }

    @Test
    void getAllReviewsShouldReturnReviews() {

        Review review = Review.builder()
                .id(UUID.randomUUID())
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent stay.")
                .createdOn(LocalDateTime.now())
                .build();

        when(reviewRepository.findAll()).thenReturn(List.of(review));

        List<ReviewDto> result = reviewService.getAllReviews();
        assertEquals(1, result.size());
        assertEquals("Nikol", result.getFirst().getReviewerName());
    }

    @Test
    void deleteReviewShouldDeleteExistingReview() {

        UUID reviewId = UUID.randomUUID();

        Review review = Review.builder()
                .id(reviewId)
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent stay.")
                .createdOn(LocalDateTime.now())
                .build();

        when(reviewRepository.findById(reviewId)).thenReturn(Optional.of(review));
        reviewService.deleteReview(reviewId);
        verify(reviewRepository).delete(review);
    }

    @Test
    void deleteReviewShouldThrowExceptionWhenReviewDoesNotExist() {
        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.findById(reviewId)).thenReturn(Optional.empty());
        assertThrows(ReviewNotFoundException.class, () -> reviewService.deleteReview(reviewId));
        verify(reviewRepository, never()).delete(any());
    }
}