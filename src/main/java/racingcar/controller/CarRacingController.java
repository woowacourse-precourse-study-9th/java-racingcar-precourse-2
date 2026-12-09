package racingcar.controller;

import java.util.function.Supplier;
import racingcar.domain.dto.CarStatus;
import racingcar.exception.RacingCarException;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.domain.Cars;

public class CarRacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public CarRacingController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void play() {
        Cars racingCars = retryUntilPass(this::readUserRacingCars);
        int tryCount = retryUntilPass(this::readUserTryCount);

        playRacing(tryCount, racingCars);

        printWinners(racingCars);
    }

    private int readUserTryCount() {
        outputView.printAskTryCountMessage();
        int tryCount = inputView.readUserInputToInt();

        return tryCount;
    }

    private Cars readUserRacingCars() {
        outputView.printAskNameMessage();
        String names = inputView.readUserInput();
        Cars racingCars = Cars.from(names);

        return racingCars;
    }

    private void playRacing(int tryCount, Cars racingCars) {
        outputView.printMoveResultMessage();

        for (int count = 0; count < tryCount; count++) {
            playOneRoundRacing(racingCars);
        }
    }

    private void playOneRoundRacing(Cars racingCars) {
        moveRacingCars(racingCars);
        printMoveResult(racingCars);
    }

    private void printMoveResult(Cars racingCars) {
        printCarStatus(racingCars);
        outputView.printEmptyLine();
    }

    private void moveRacingCars(Cars racingCars) {
        racingCars.move();
    }

    private void printCarStatus(Cars racingCars) {
        for (CarStatus carStatus : racingCars.getCarsStatuses()) {
            outputView.printCarStatus(carStatus);
        }
    }

    private void printWinners(Cars racingCars) {
        outputView.printRacingWinner(racingCars.findRacingWinner());
    }

    private <T> T retryUntilPass(Supplier<T> method) {
        while (true) {
            try {
                return method.get();
            } catch (RacingCarException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
