package racingcar.view.io;

import racingcar.view.OutputMessage;

public class Printer {



    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printOutputMessage(OutputMessage outputMessage) {
        printMessage(outputMessage.getMessage());
    }
}
