package racingcar.view;

import java.util.Collections;
import racingcar.domain.dto.CarStatus;
import racingcar.domain.dto.RacingWinner;

public class OutputView {
    public void printAskNameMessage() {
        printlnMessage(OutputMessage.ASK_NAME_MESSAGE);
    }

    public void printAskTryCountMessage() {
        printlnMessage(OutputMessage.ASK_TRY_COUNT_MESSAGE);
    }

    public void printMoveResultMessage() {
        printEmptyLine();
        printlnMessage(OutputMessage.EXECUTE_RESULT_MESSAGE);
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

    public void printRacingWinner(RacingWinner racingWinner) {
        StringBuilder sb = new StringBuilder();

        sb.append(OutputMessage.WINNER_MESSAGE.getMessage())
                .append(OutputMessage.COLON_DELIMITER.getMessage())
                .append(winnerListToString(racingWinner));

        printlnString(sb.toString());
    }

    private String winnerListToString(RacingWinner racingWinners) {
        return String.join(", ", racingWinners.getWinnerList());
    }

    public void printErrorMessage(String message) {
        System.out.println(message);
    }

    public void printEmptyLine() {
        System.out.println();
    }

    private void printlnString(String message) {
        System.out.println(message);
    }

    private void printlnMessage(OutputMessage message) {
        System.out.println(message.getMessage());
    }
}
