package racingcar.view;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.exception.RacingCarException;

class InputValidatorTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void 입력이_비어_있으면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> InputValidator.validateNullOrEmpty(input))
                .isInstanceOf(RacingCarException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "1a", "-1", "+1", " 5"})
    void 숫자가_아니면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> InputValidator.validateParseInt(input))
                .isInstanceOf(RacingCarException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"2147483648", "99999999999"})
    void int_범위를_넘으면_예외가_발생한다(String input) {
        assertThatThrownBy(() -> InputValidator.validateParseInt(input))
                .isInstanceOf(RacingCarException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "5", "2147483647"})
    void 범위_안의_숫자면_예외가_발생하지_않는다(String input) {
        assertThatCode(() -> InputValidator.validateParseInt(input))
                .doesNotThrowAnyException();
    }
}