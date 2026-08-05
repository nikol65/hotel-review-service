package bg.softuni.hotel_review_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank(message = "Reviewer name is required.")
    @Size(min = 2, max = 50,
            message = "Reviewer name must be between 2 and 50 characters.")
    @Column(name = "reviewer_name", nullable = false, length = 50)
    private String reviewerName;

    @NotNull(message = "Rating is required.")
    @Min(value = 1, message = "Rating must be at least 1.")
    @Max(value = 5, message = "Rating must not exceed 5.")
    @Column(name = "rating", nullable = false)
    private Integer rating;

    @NotBlank(message = "Comment is required.")
    @Size(min = 5, max = 1000,
            message = "Comment must be between 5 and 1000 characters.")
    @Column(name = "comment", nullable = false, length = 1000)
    private String comment;

    @NotNull
    @Column(name = "created_on", nullable = false, updatable = false)
    private LocalDateTime createdOn;
}
