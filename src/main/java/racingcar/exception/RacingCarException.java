package racingcar.exception;

public class RacingCarException extends IllegalArgumentException {
    public RacingCarException(RacingCarErrorMessage message) {
        super(message.getMessage());
    }
}
