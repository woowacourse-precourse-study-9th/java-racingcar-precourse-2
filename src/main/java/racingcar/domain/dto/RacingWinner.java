package racingcar.domain.dto;

import java.util.ArrayList;
import java.util.List;

public class RacingWinner {
    private final List<String> winners;

    private RacingWinner(List<String> winners) {
        this.winners = new ArrayList<>(winners);
    }

    public static RacingWinner of(List<String> winners) {
        return new RacingWinner(winners);
    }

    public List<String> getWinnerList() {
        return new ArrayList<>(winners);
    }
}
