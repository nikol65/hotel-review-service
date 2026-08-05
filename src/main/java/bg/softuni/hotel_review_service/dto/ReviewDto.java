package bg.softuni.hotel_review_service.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {

    public UUID id;
    public String reviewerName;
    public Integer rating;
    public String comment;
    public LocalDateTime createdOn;
}
