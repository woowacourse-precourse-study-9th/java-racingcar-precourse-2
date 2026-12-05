package racingcar.model;

import racingcar.exception.RacingException;

public class Car {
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


}
