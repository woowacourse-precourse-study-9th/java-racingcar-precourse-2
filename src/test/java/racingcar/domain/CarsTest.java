package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.dto.CarStatus;
import racingcar.exception.RacingCarException;

class CarsTest {

    @Test
    void 쉼표로_구분된_이름으로_자동차들을_생성한다() {
        Cars cars = Cars.from("pobi,woni,jun");

        assertThat(namesOf(cars)).containsExactly("pobi", "woni", "jun");
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobi,,jun", "pobi,woni,", ",pobi"})
    void 빈_이름이_섞여_있으면_예외가_발생한다(String names) {
        assertThatThrownBy(() -> Cars.from(names))
                .isInstanceOf(RacingCarException.class);
    }

    @Test
    void 가장_멀리_간_자동차가_단독_우승한다() {
        assertRandomNumberInRangeTest(() -> {
            Cars cars = Cars.from("pobi,woni");
            cars.move();

            assertThat(cars.findRacingWinner().getWinnerList()).containsExactly("pobi");
        }, 4, 3);
    }

    @Test
    void 가장_멀리_간_자동차가_여럿이면_공동_우승한다() {
        assertRandomNumberInRangeTest(() -> {
            Cars cars = Cars.from("pobi,woni,jun");
            cars.move();

            assertThat(cars.findRacingWinner().getWinnerList()).containsExactly("pobi", "jun");
        }, 4, 3, 5);
    }

    @Test
    void 우승자가_마지막_자동차가_아니어도_올바르게_찾는다() {
        assertRandomNumberInRangeTest(() -> {
            Cars cars = Cars.from("pobi,woni,jun");
            cars.move();

            assertThat(cars.findRacingWinner().getWinnerList()).containsExactly("woni");
        }, 3, 4, 3);
    }

    private List<String> namesOf(Cars cars) {
        return cars.getCarsStatuses().stream()
                .map(CarStatus::getName)
                .collect(Collectors.toList());
    }
}