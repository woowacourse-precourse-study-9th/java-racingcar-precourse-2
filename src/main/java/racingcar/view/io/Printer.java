package racingcar.view.io;

import racingcar.view.OutputMessage;

public class Printer {

    public void printMessageUsingFormat(String format , Object... args){
        System.out.printf(format,args);
        System.out.println();
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMessage(OutputMessage outputMessage) {
        printMessage(outputMessage.getMessage());
    }
}
