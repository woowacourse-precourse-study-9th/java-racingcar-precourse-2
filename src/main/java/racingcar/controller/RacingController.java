package racingcar.controller;

import racingcar.exception.RacingException;
import racingcar.model.Car;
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
        List<Car> cars = retryHandler.getOrRetry(this::readCarNames);
    }

    private List<Car> readCarNames() {

        List<Car> cars = inputView.readCarNames()
                .stream()
                .map(Car::new)
                .collect(Collectors.toList());
        validateDuplicateCarName(cars);
        validateMoreThanTwo(cars);
        return cars;

    }

    private void validateMoreThanTwo(List<Car> cars) {
        if(cars.size() <2){
            throw RacingException.INVALID_CARS_SIZE.makeException();
        }
    }

    private void validateDuplicateCarName(List<Car> cars) {
    }
}
