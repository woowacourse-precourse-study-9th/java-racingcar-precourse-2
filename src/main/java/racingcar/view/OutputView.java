package racingcar.view;

import racingcar.view.io.Printer;

public class OutputView {

    Printer printer = new Printer();

    public void newLine() {
        printer.printMessage("");
    }

    public void printException(IllegalArgumentException e) {
        printer.printMessage(e.getMessage());
    }
}
