package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.dto.CarStatus;
import racingcar.domain.dto.RacingWinner;

public class Cars {
    private static final int CAR_NAMES_SPLIT_LIMIT = -1;
    private static final String CAR_NAMES_DELIMITER = ",";
    private static final int INIT_MAX_POSITION = -1;

    private final List<Car> carList;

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

    public void move() {
        for (Car car : carList) {
            car.move();
        }
    }

    public List<CarStatus> getCarsStatuses() {
        List<CarStatus> carsStatus = new ArrayList<>();
        for (Car car : carList) {
            carsStatus.add(car.getCarStatus());
        }

        return carsStatus;
    }

    public RacingWinner findRacingWinner() {
        List<String> winnerList = new ArrayList<>();
        int maxPosition = findMaxPosition();

        for (CarStatus carStatus : getCarsStatuses()) {
            if (maxPosition == carStatus.getPosition()) {
                winnerList.add(carStatus.getName());
            }
        }

        return RacingWinner.of(winnerList);
    }

    private int findMaxPosition() {
        int maxPosition = INIT_MAX_POSITION;
        for (CarStatus carStatus : getCarsStatuses()) {
            int carPosition = carStatus.getPosition();
            if (maxPosition < carPosition) {
                maxPosition = carPosition;
            }
        }

        return maxPosition;
    }

}
