package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CarTest {
	@ParameterizedTest
	@ValueSource(strings = {"a", "pobi", "abcde", "자동차", "123"})
	@DisplayName("공백 없는 1~5자 이름으로 자동차를 생성한다")
	void acceptValidName(String name) {
		assertThatCode(() -> new Car(name)).doesNotThrowAnyException();
	}

	@Test
	@DisplayName("null 이름은 거부한다")
	void rejectNullName() {
		assertInvalidName(null);
	}

	@Test
	@DisplayName("빈 이름은 거부한다")
	void rejectEmptyName() {
		assertInvalidName("");
	}

	@ParameterizedTest
	@ValueSource(strings = {"abcdef", "자동차이름초과"})
	@DisplayName("5자를 초과한 이름은 거부한다")
	void rejectLongName(String name) {
		assertInvalidName(name);
	}

	@ParameterizedTest
	@ValueSource(strings = {" ", " pobi", "pobi ", "po bi", "po\tbi", "po\nbi", "po\u00A0bi"})
	@DisplayName("앞뒤 또는 중간에 공백 문자가 있는 이름은 거부한다")
	void rejectWhitespaceInName(String name) {
		assertInvalidName(name);
	}

	private void assertInvalidName(String name) {
		assertThatThrownBy(() -> new Car(name))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageStartingWith("[ERROR]");
	}
}
