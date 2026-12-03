package racingcar.domain;

public class CarRacing {
    private final Cars cars;

    public CarRacing(Cars cars) {
        this.cars = cars;
    }

    public void startRacing(int tryCount){
        for(int i = 0; i < tryCount; i++){
            cars.move();
        }
    }
}
