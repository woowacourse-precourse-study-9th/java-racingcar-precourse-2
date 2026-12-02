package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MIN_MOVE_VALUE = 4;
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    public void move() {
        int number = getRandomNumber();
        moveIfPossible(number);
    }

    private void moveIfPossible(int number) {
        if (number >= MIN_MOVE_VALUE) {
            position++;
        }
    }

    private static int getRandomNumber() {
        return Randoms.pickNumberInRange(0, 9);
    }
}
