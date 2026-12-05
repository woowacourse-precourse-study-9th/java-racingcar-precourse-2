package racingcar.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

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

}