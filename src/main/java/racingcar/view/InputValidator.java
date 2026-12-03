package racingcar.view;

import racingcar.exception.RacingCarErrorMessage;
import racingcar.exception.RacingCarException;

public class InputValidator {

    private InputValidator() {
    }

    public static void validateNullOrEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new RacingCarException(RacingCarErrorMessage.INPUT_NULL_OR_EMPTY);
        }
    }

    public static void validateIsNumeric(String input) {
        for (char c : input.toCharArray()) {
            if (c < '0' || '9' < c) {
                throw new RacingCarException(RacingCarErrorMessage.INPUT_NOT_NUMERIC);
            }
        }
    }

    public static void validateParseInt(String input) {
        validateIsNumeric(input);

        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new RacingCarException(RacingCarErrorMessage.INPUT_NUMBER_OUT_OF_RANGE);
        }
    }
}