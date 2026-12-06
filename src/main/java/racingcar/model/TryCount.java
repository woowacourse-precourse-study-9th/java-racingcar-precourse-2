package racingcar.model;

import racingcar.exception.RacingException;

public class TryCount {
    public static final int MIN_NUMBER = 1;

    private int count ;
    public TryCount(int count) {
        validatePositive(count);
        this.count = count;
    }

    private void validatePositive(int input) {
        if(input < MIN_NUMBER){
            throw RacingException.INVALID_INPUT_NUMBER_POSITIVE.makeException();
        }
    }



    public boolean hasRemain() {
        return count > 0;
    }

    public void decrease() {
        count--;
    }
}
