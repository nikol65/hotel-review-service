package bg.softuni.hotel_review_service.controller;

import bg.softuni.hotel_review_service.dto.ReviewDto;
import bg.softuni.hotel_review_service.service.ReviewService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReviewController.class)
class ReviewControllerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReviewService reviewService;

    @Test
    void getAllReviewsShouldReturnOk() throws Exception {

        ReviewDto review = ReviewDto.builder()
                .id(UUID.randomUUID())
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent stay.")
                .createdOn(LocalDateTime.now())
                .build();

        when(reviewService.getAllReviews())
                .thenReturn(List.of(review));

        mockMvc.perform(get("/reviews"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].reviewerName")
                        .value("Nikol"))
                .andExpect(jsonPath("$[0].rating")
                        .value(5));
    }

    @Test
    void createReviewShouldReturnCreated() throws Exception {

        ReviewDto createdReview = ReviewDto.builder()
                .id(UUID.randomUUID())
                .reviewerName("Nikol")
                .rating(5)
                .comment("Excellent stay.")
                .createdOn(LocalDateTime.now())
                .build();

        when(reviewService.createReview(any()))
                .thenReturn(createdReview);

        mockMvc.perform(post("/reviews")
                        .contentType("application/json")
                        .content("""
                                {
                                  "reviewerName": "Nikol",
                                  "rating": 5,
                                  "comment": "Excellent stay."
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.reviewerName")
                        .value("Nikol"))
                .andExpect(jsonPath("$.rating")
                        .value(5));
    }

    @Test
    void createReviewShouldReturnBadRequestForInvalidData()
            throws Exception {

        mockMvc.perform(post("/reviews")
                        .contentType("application/json")
                        .content("""
                                {
                                  "reviewerName": "",
                                  "rating": 10,
                                  "comment": "Bad"
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deleteReviewShouldReturnNoContent()
            throws Exception {

        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/reviews/{id}", id))
                .andExpect(status().isNoContent());

        verify(reviewService).deleteReview(id);
    }
}