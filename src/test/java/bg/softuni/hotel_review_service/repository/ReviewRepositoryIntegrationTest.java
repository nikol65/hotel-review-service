package bg.softuni.hotel_review_service.repository;

import bg.softuni.hotel_review_service.entity.Review;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ReviewRepositoryIntegrationTest {

    @Autowired
    private ReviewRepository reviewRepository;

    @Test
    void shouldSaveAndFindReview() {

        Review review = Review.builder()
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent hotel stay.")
                .createdOn(LocalDateTime.now())
                .build();

        Review savedReview =
                reviewRepository.save(review);

        assertNotNull(savedReview.getId());

        Review foundReview =
                reviewRepository.findById(savedReview.getId())
                        .orElseThrow();

        assertEquals("Nikol", foundReview.getReviewerName());
        assertEquals(5, foundReview.getRating());
        assertEquals(
                "Excellent hotel stay.",
                foundReview.getComment()
        );
    }
}