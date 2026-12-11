package racingcar.generator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RandomNumberGeneratorTest {
	@Test
	@DisplayName("생성한 난수는 0~9 범위에 있다")
	void generateNumberWithinRange() {
		NumberGenerator numberGenerator = new RandomNumberGenerator();

		assertThat(numberGenerator.generate()).isBetween(0, 9);
	}

	@ParameterizedTest
	@ValueSource(ints = {0, 9})
	@DisplayName("지정된 0~9 난수 API가 반환한 경계값을 그대로 전달한다")
	void returnNumberFromRequiredApi(int expected) {
		assertRandomNumberInRangeTest(() -> {
			NumberGenerator numberGenerator = new RandomNumberGenerator();

			assertThat(numberGenerator.generate()).isEqualTo(expected);
		}, expected);
	}
}
