package bg.softuni.hotel_review_service.exception;

public class InvalidReviewDataException extends RuntimeException {

    public InvalidReviewDataException(String message) {
        super(message);
    }
}