package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class CarTest {

    @ParameterizedTest()
    @ValueSource(strings = {"car","car2","car3"} )
    void 이름이_1_5글자_사이면_통과(String input){
        Car car = new Car(input);
    }

    @ParameterizedTest()
    @ValueSource(strings = {"car122","car222"," "} )
    void 이름이_1_5글자_사이가_아니면_예외(String input){
        assertThatThrownBy(() ->  new Car(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 사_미만이면_이동안함(){
        Car car = new Car("car");
        car.tryMove(1);
        assertThat(car.getPosition()).isEqualTo(0);

    }
    @Test
    void 사_이상이면_이동(){
        Car car = new Car("car");
        car.tryMove(4);
        assertThat(car.getPosition()).isEqualTo(1);
    }

}