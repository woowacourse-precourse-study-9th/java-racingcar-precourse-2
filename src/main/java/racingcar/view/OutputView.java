package racingcar.view;

import racingcar.view.io.Printer;

public class OutputView {
    private final String ERROR_FORMAT = "[ERROR] ";
    Printer printer = new Printer();

    public void newLine() {
        printer.printMessage("");
    }

    public void printException(IllegalArgumentException e) {
        printer.printMessage(ERROR_FORMAT+e.getMessage());
    }
}
