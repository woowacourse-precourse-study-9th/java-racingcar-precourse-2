package racingcar.exception;

public enum RacingException {
    INVALID_INPUT_FORMAT("입력 형식이 잘못되었습니다"),
    BLANK_INPUT("입력 값이 비어있습니다.");

    private final String message;
    private final IllegalArgumentException exception;

    RacingException(String message) {
        this.message = message;
        this.exception = new IllegalArgumentException(this.message);
    }

    public IllegalArgumentException makeException() {
        return exception;
    }
}
