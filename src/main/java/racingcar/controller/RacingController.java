package racingcar.controller;

import racingcar.exception.RacingException;
import racingcar.model.Car;
import racingcar.model.Cars;
import racingcar.model.handler.RetryHandler;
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
    }

    private Cars readCarNames() {

        List<Car> cars = inputView.readCarNames()
                .stream()
                .map(Car::new)
                .collect(Collectors.toList());

        return new Cars(cars);

    }


}
