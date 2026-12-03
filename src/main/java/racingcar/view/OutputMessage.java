package racingcar.view;

public enum OutputMessage {
    ASK_TRY_COUNT_MESSAGE("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    ASK_NAME_MESSAGE("시도할 회수는 몇회인가요?"),
    EXECUTE_RESULT_MESSAGE("\n실행 결과"),
    WINNER_MESSAGE("최종 우승자"),
    DASH_MARK("-"),
    COLON_DELIMITER(" : ");

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
