package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingWinner {
    private final String winnerName;

    private RacingWinner(String name) {
        this.winnerName = name;
    }

    public static RacingWinner of(String name){
        return new RacingWinner(name);
    }

    public String getWinnerList() {
        return winnerName;
    }
}
