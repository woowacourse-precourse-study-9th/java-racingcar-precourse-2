package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.exception.handler.RetryHandler;
import racingcar.model.Result;
import racingcar.model.TryCount;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.Collectors;

public class RacingController {
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    RetryHandler retryHandler = new RetryHandler();

    public void run(){
        Cars cars = retryHandler.getOrRetry(this::readCarNames);
        TryCount tryCount = retryHandler.getOrRetry(this::readTryCount);
        outputView.printResultMessage();
        while (tryCount.hasRemain()){
            racing(cars);
            tryCount.decrease();
        }
        outputView.printRacingResult(new Result(cars));
    }

    private void racing(Cars cars) {
        List<Car> carList = cars.moveForeach();
        outputView.printRacing(carList);
    }

    private TryCount readTryCount() {
        return new TryCount(inputView.readTryCount());
    }

    private Cars readCarNames() {

        List<Car> cars = inputView.readCarNames()
                .stream()
                .map(Car::new)
                .collect(Collectors.toList());

        return new Cars(cars);

    }


}
