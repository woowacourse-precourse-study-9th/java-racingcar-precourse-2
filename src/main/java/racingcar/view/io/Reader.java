package racingcar.view.io;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.RacingException;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Reader {


    public List<String> readCarNames(String delimiter) {

        String input = Console.readLine();
        validateNotEndDelimiter(input, delimiter);
        List<String> inputs = Arrays.stream(input.split(delimiter))
                .map(String::trim)
                .collect(Collectors.toList());

        inputs.forEach(this::validateNotBLANK);

        return inputs;
    }

    private void validateNotBLANK(String input) {
        if(input.isEmpty() || input.equals(" ")){
            throw RacingException.BLANK_INPUT.makeException();
        }
    }

    private void validateNotEndDelimiter(String input, String delimiter) {
        if(input.endsWith(delimiter)){
            throw RacingException.INVALID_INPUT_FORMAT.makeException();
        }
    }

    public int getInteger() {
        return parseInt(Console.readLine());
    }

    private int parseInt(String input) {

        try{
            return Integer.parseInt(input);
        } catch (NumberFormatException e){
            throw  RacingException.INVALID_INPUT_NUMBER.makeException();
        }
    }




}
