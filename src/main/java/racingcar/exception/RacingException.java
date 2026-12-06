package racingcar.exception;

public enum RacingException {
    INVALID_INPUT_FORMAT("입력 형식이 잘못되었습니다"),
    BLANK_INPUT("입력 값이 비어있습니다."),
    INVALID_CAR_NAME("자동차 이름은 1~5글자 사이여야 합니다."),
    INVALID_CARS_SIZE("자동차는 2대 이상이여야 합니다."),
    DUPLICATED_CAR_NAME("자동차 이름이 중복입니다."),
    INVALID_INPUT_NUMBER("숫자를 입력하셔야 합니다."),
    INVALID_INPUT_NUMBER_POSITIVE("1 이상의 숫자를 입력하셔야 합니다.");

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
