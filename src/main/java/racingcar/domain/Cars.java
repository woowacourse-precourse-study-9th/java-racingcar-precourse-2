package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import racingcar.CarStatus;

public class Cars {
    private static final int CAR_NAMES_SPLIT_LIMIT = -1;
    private static final String CAR_NAMES_DELIMITER = ",";

    private List<Car> carList;

    private Cars(List<Car> carList) {
        this.carList = new ArrayList<>(carList);
    }

    public static Cars from(String names) {
        List<Car> carListFromInput = new ArrayList<>();
        for (String name : names.split(CAR_NAMES_DELIMITER, CAR_NAMES_SPLIT_LIMIT)) {
            carListFromInput.add(Car.from(name));
        }

        return new Cars(carListFromInput);
    }

    public List<CarStatus> move() {
        List<CarStatus> result = new ArrayList<>();
        for (Car car : carList) {
            result.add(car.move());
        }

        return result;
    }

}
