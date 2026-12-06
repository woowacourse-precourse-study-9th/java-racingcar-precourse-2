package racingcar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Result {

    private List<Car> result;

    public Result(Cars cars) {

        this.result = decideWinners(cars.getCars());

    }

    private List<Car> decideWinners(List<Car> cars) {
        Car winnerCar = Collections.max(cars);

        return cars.stream()
                .filter(car -> car.isSamePosition(winnerCar))
                .collect(Collectors.toList());
    }

    public List<Car> getResult() {
        return result;
    }
}
