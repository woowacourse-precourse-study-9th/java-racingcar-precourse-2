package racingcar.view;

public enum OutputMessage {
    READ_CAR_NAMES_MESSAGE("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    READ_TRY_COUNT_MESSAGE("시도할 회수는 몇회인가요?"),
    EXECUTE_RESULT_MESSAGE("실행 결과");
    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
