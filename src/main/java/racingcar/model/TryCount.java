package racingcar.model;

import racingcar.exception.RacingException;

public class TryCount {
    public static final int MIN_NUMBER = 1;

    private final int count ;

    public TryCount(int count) {
        validatePositive(count);
        this.count = count;
    }

    private void validatePositive(int input) {
        if(input < MIN_NUMBER){
            throw RacingException.INVALID_INPUT_NUMBER_POSITIVE.makeException();
        }
    }
}
