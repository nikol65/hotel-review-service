package bg.softuni.hotel_review_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewCreateRequest {

    @NotBlank(message = "Reviewer name is required.")
    @Size(min = 2, max = 50,
            message = "Reviewer name must be between 2 and 50 characters.")
    private String reviewerName;

    @NotNull(message = "Rating is required.")
    @Min(value = 1, message = "Rating must be at least 1.")
    @Max(value = 5, message = "Rating must be at most 5.")
    private Integer rating;

    @NotBlank(message = "Comment is required.")
    @Size(min = 5, max = 1000,
            message = "Comment must be between 5 and 1000 characters.")
    private String comment;}
