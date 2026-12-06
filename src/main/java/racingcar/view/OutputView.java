package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Result;
import racingcar.view.io.Printer;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OutputView {
    private final static String ERROR_FORMAT = "[ERROR] ";
    Printer printer = new Printer();

    public void newLine() {
        printer.printMessage("");
    }

    public void printException(IllegalArgumentException e) {
        printer.printMessage(ERROR_FORMAT+e.getMessage());
    }

    public void printResultMessage() {
        newLine();
        printer.printMessage(OutputMessage.EXECUTE_RESULT_MESSAGE);
    }

    public void printRacing(List<Car> carList) {

        for(Car car : carList){
            String bar = toBar(car.getPosition());
            printer.printMessageUsingFormat("%s : %s",car.getName(), bar);
        }

        newLine();
    }

    private String toBar(int position){
        return Stream.generate(() -> "-")
                .limit(position)
                .collect(Collectors.joining());
    }

    public void printRacingResult(Result result) {
        String winners = toWinner(result);
        printer.printMessageUsingFormat("%s : %s","최종 우승자",winners);

    }

    private String toWinner(Result result){
        return result.getResult().stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }
}
