package ie.atu.rollcallservice.exception;

public class InvalidAttendanceException extends RuntimeException {

    public InvalidAttendanceException(String message) {
        super(message);
    }
}