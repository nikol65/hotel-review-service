package bg.softuni.hotel_review_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {

    private UUID id;
    private String reviewerName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdOn;
}