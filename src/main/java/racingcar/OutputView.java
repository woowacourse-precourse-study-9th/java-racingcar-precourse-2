package racingcar;

import java.util.Collections;

public class OutputView {
    public void printAskNameMessage() {
        printlnMessage(OutputMessage.ASK_NAME_MESSAGE);
    }

    public void printAskTryCountMessage() {
        printlnMessage(OutputMessage.ASK_TRY_COUNT_MESSAGE);
    }

    public void printMoveResultMessage() {
        printlnMessage(OutputMessage.EXECUTE_RESULT);
    }

    public void printCarStatus(CarStatus carStatus) {
        StringBuilder sb = new StringBuilder();

        sb.append(carStatus.getName())
                .append(OutputMessage.COLON_DELIMITER.getMessage())
                .append(positionToDistanceMark(carStatus.getPosition()));

        printlnString(sb.toString());
    }

    private String positionToDistanceMark(int position) {
        return String.join("", Collections.nCopies(position, OutputMessage.DASH_MARK.getMessage()));
    }

    private void printlnString(String message) {
        System.out.println(message);
    }

    private void printlnMessage(OutputMessage message) {
        System.out.println(message.getMessage());
    }
}
