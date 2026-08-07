package bg.softuni.hotel_review_service.mapper;

import bg.softuni.hotel_review_service.dto.ReviewCreateRequest;
import bg.softuni.hotel_review_service.dto.ReviewDto;
import bg.softuni.hotel_review_service.entity.Review;

import java.time.LocalDateTime;

public class ReviewMapper {

    public static Review toReviewEntity(ReviewCreateRequest reviewCreateRequest){
        return Review.builder()
                .reviewerName(reviewCreateRequest.getReviewerName())
                .rating(reviewCreateRequest.getRating())
                .comment(reviewCreateRequest.getComment())
                .createdOn(LocalDateTime.now())
                .build();
    }

    public static ReviewDto toReviewDto(Review review){
        return ReviewDto.builder()
                .id(review.getId())
                .reviewerName(review.getReviewerName())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdOn(review.getCreatedOn())
                .build();
    }
}
