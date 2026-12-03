package racingcar.exception;

public enum RacingCarErrorMessage {
    CAR_NAME_OUT_OF_RANGE("자동차의 이름의 길이는 5 이하로 가능합니다."),
    INPUT_NULL_OR_EMPTY("입력값이 null이거나 빈값입니다."),
    INPUT_NOT_NUMERIC("입력값이 숫자가 아닙니다."),
    INPUT_NUMBER_OUT_OF_RANGE("입력한 숫자가 범위를 벗어났습니다.");

    private static final String ERROR = "[ERROR] ";

    private final String message;

    RacingCarErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR + message;
    }
}
