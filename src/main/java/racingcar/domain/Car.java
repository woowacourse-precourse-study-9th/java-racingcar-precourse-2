package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.dto.CarStatus;
import racingcar.view.InputValidator;

public class Car {
    private static final int MIN_MOVE_VALUE = 4;
    public static final int INIT_POSITION = 0;
    private final String name;
    private int position;

    private Car(String name) {
        this.position = INIT_POSITION;
        this.name = name;
    }

    public static Car from(String name) {
        validateCarName(name);
        return new Car(name);
    }

    public void move() {
        int number = getRandomNumber();
        moveIfPossible(number);
    }

    public CarStatus getCarStatus() {
        return CarStatus.of(name, position);
    }

    private static void validateCarName(String name) {
        InputValidator.validateNullOrEmpty(name);
        if (name.length() > 5) {
            throw new IllegalArgumentException("[ERROR] 자동차의 이름의 길이는 5 이하로 가능합니다.");
        }
    }

    private void moveIfPossible(int number) {
        if (number >= MIN_MOVE_VALUE) {
            position++;
        }
    }

    private int getRandomNumber() {
        return Randoms.pickNumberInRange(INIT_POSITION, 9);
    }
}
