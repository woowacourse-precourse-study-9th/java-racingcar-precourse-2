package racingcar.model;

import racingcar.exception.RacingException;

import java.util.List;

public class Cars {

    private final List<Car> cars;

    public Cars(List<Car> cars) {

        validateDuplicateCarName(cars);
        validateMoreThanTwo(cars);

        this.cars = cars;
    }

    private void validateMoreThanTwo(List<Car> cars) {
        if(cars.size() <2){
            throw RacingException.INVALID_CARS_SIZE.makeException();
        }
    }

    private void validateDuplicateCarName(List<Car> cars) {
    }
}
