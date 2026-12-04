package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.RacingCarException;

class CarTest {

    @ParameterizedTest
    @ValueSource(strings = {"a", "pobi", "abcde"})
    void 이름이_5자_이하면_자동차를_생성한다(String name) {
        assertThatCode(() -> Car.from(name))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdef", "javaji"})
    void 이름이_5자를_넘으면_예외가_발생한다(String name) {
        assertThatThrownBy(() -> Car.from(name))
                .isInstanceOf(RacingCarException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void 이름이_비어_있으면_예외가_발생한다(String name) {
        assertThatThrownBy(() -> Car.from(name))
                .isInstanceOf(RacingCarException.class);
    }

    @Test
    void 처음_위치는_0이다() {
        Car car = Car.from("pobi");

        assertThat(car.getCarStatus().getPosition()).isZero();
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 9})
    void 무작위_값이_4_이상이면_전진한다(int randomValue) {
        assertRandomNumberInRangeTest(() -> {
            Car car = Car.from("pobi");
            car.move();

            assertThat(car.getCarStatus().getPosition()).isEqualTo(1);
        }, randomValue);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 3})
    void 무작위_값이_3_이하면_멈춘다(int randomValue) {
        assertRandomNumberInRangeTest(() -> {
            Car car = Car.from("pobi");
            car.move();

            assertThat(car.getCarStatus().getPosition()).isZero();
        }, randomValue);
    }
}