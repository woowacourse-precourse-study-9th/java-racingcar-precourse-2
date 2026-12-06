package racingcar.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class CarsTest {



    @Test
    void 자동차_2대이상_중복없으면_성공(){
        List<Car> cars = Arrays.asList(new Car("pobi"), new Car("woni"));
        assertThatCode(() -> new Cars(cars))
                .doesNotThrowAnyException();
    }

    @Test
    void 자동차_1대라면_예외(){
        List<Car> cars = Arrays.asList(new Car("pobi"));
        assertThatThrownBy(() -> new Cars(cars))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    void 자동차_이름이_중복이라면_예외(){
        List<Car> cars = Arrays.asList(new Car("pobi"), new Car("pobi"));
        assertThatThrownBy(() -> new Cars(cars))
                .isInstanceOf(IllegalArgumentException.class);
    }
}