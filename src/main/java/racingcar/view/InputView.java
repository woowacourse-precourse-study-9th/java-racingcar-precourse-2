package racingcar.view;

import racingcar.view.io.Printer;
import racingcar.view.io.Reader;

import java.util.List;

public class InputView {
    private final String DELIMITER = ",";
    Printer printer = new Printer();
    Reader reader = new Reader();

    public List<String> readCarNames() {
        printer.printMessage(OutputMessage.READ_CAR_NAMES_MESSAGE);

        return reader.readCarNames(DELIMITER);
    }

    public int readTryCount() {
        printer.printMessage(OutputMessage.READ_TRY_COUNT_MESSAGE);

        return reader.getInteger();
    }
}
