package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.exception.RacingException;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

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
        int count = (int) cars.stream()
                .distinct()
                .count();

        if(cars.size() != count){
            throw RacingException.DUPLICATED_CAR_NAME.makeException();
        }
    }

    public void foreach() {
        for (Car car : cars) {
            car.tryMove(Randoms.pickNumberInRange(0, 9));
        }
    }
}
