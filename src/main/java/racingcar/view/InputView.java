package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String readUserInput() {
        String input = Console.readLine();
        InputValidator.validateNullOrEmpty(input);

        return input;
    }

    public int readUserInputToInt() {
        String input = readUserInput();
        InputValidator.validateParseInt(input);

        return Integer.parseInt(input);
    }
}
