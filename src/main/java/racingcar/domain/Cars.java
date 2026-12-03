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

    public void move(){
        for(Car car : carList){
            car.move();
        }
    }

    public List<CarStatus> getCarsStatuses() {
        List<CarStatus> carsStatus = new ArrayList<>();
        for (Car car : carList) {
            carsStatus.add(car.getCarStatus());
        }

        return new ArrayList<>(carsStatus);
    }

    public List<RacingWinner> getRacingWinner(){
        List<RacingWinner> winnerList = new ArrayList<>();
        List<CarStatus> carStatuses = getCarsStatuses();

        int maxPosition = -1;
        for(CarStatus carStatus : carStatuses){
            int position = carStatus.getPosition();

            if(position < maxPosition){
                continue;
            }

            if(position > maxPosition){
                maxPosition = position;
                winnerList = new ArrayList<>();
            }
            winnerList.add(RacingWinner.of(carStatus.getName()));
        }

        return new ArrayList<>(winnerList);
    }

}
