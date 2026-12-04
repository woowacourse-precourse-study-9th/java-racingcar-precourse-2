package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.dto.CarStatus;
import racingcar.exception.RacingCarErrorMessage;
import racingcar.exception.RacingCarException;

public class Car {
    private static final int MIN_MOVE_VALUE = 4;
    private static final int INIT_POSITION = 0;
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;
    private static final int MAX_NAME_LENGTH = 5;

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

    private void moveIfPossible(int number) {
        if (number >= MIN_MOVE_VALUE) {
            position++;
        }
    }

    private int getRandomNumber() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }

    private static void validateCarName(String name) {
        validateNullOrEmpty(name);

        if (name.length() > MAX_NAME_LENGTH) {
            throw new RacingCarException(RacingCarErrorMessage.CAR_NAME_OUT_OF_RANGE);
        }
    }

    private static void validateNullOrEmpty(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new RacingCarException(RacingCarErrorMessage.INPUT_NULL_OR_EMPTY);
        }
    }
}
