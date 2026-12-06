package racingcar.model;

import racingcar.exception.RacingException;

import java.util.Objects;

public class Car implements Comparable<Car>{


    private final String name;


    private int position = 0;

    public Car(String name) {
        validateNameLengthRange(name);
        this.name = name;
    }

    // 추가 기능 구현

    private void validateNameLengthRange(String name) {
        name = name.trim();
        if(name.length() < 1 || name.length() > 5){
            throw RacingException.INVALID_CAR_NAME.makeException();
        }
    }



    public void tryMove(int randomNumber ) {

        if(isMove(randomNumber)){
            move();
        }
    }

    private boolean isMove(int number) {
        return number >3;
    }

    private void move() {
        position++;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return position == car.position && Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, position);
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Car other) {
        return Integer.compare(this.position, other.position);
    }

    public boolean isSamePosition(Car other) {
        return position == other.position;
    }
}
