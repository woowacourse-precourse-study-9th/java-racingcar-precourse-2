package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.CarStatus;
import racingcar.InputValidator;

public class Car {
    private static final int MIN_MOVE_VALUE = 4;
    private final String name;
    private int position = 0;

    private Car(String name) {
        this.name = name;
    }

    public static Car from(String name){
        validateCarName(name);
        return new Car(name);
    }

    public CarStatus move() {
        int number = getRandomNumber();
        moveIfPossible(number);

        return CarStatus.of(name,position);
    }

    private static void validateCarName(String name){
        InputValidator.validateNullOrEmpty(name);
        if(name.length() > 5){
            throw new IllegalArgumentException("[ERROR] 자동차의 이름의 길이는 5 이하로 가능합니다.");
        }
    }

    private void moveIfPossible(int number) {
        if (number >= MIN_MOVE_VALUE) {
            position++;
        }
    }

    private int getRandomNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
