package racingcar.view.io;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Reader {

    public List<String> readCarNames(String DELIMITER) {

        String input = Console.readLine();

        return Arrays.stream(input.split(DELIMITER,-1))
                .collect(Collectors.toList());
    }

}
