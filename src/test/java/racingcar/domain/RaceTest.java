package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RaceTest {
	@Test
	@DisplayName("쉼표로 자동차 이름을 분리하고 입력 순서를 유지한다")
	void preserveCarNameOrder() {
		Race race = Race.from("woni,pobi,jun");

		assertThat(race.getCarNames()).containsExactly("woni", "pobi", "jun");
	}

	@Test
	@DisplayName("자동차 한 대로도 경주를 생성할 수 있다")
	void acceptSingleCar() {
		Race race = Race.from("pobi");

		assertThat(race.getCarNames()).containsExactly("pobi");
	}

	@Test
	@DisplayName("null 입력은 거부한다")
	void rejectNullInput() {
		assertInvalidInput(null);
	}

	@ParameterizedTest
	@ValueSource(strings = {"", ",", ",pobi", "pobi,", "pobi,,woni", "pobi,woni,,"})
	@DisplayName("빈 이름이나 쉼표로 생긴 빈 항목은 거부한다")
	void rejectEmptyNames(String input) {
		assertInvalidInput(input);
	}

	@ParameterizedTest
	@ValueSource(strings = {"pobi,pobi", "pobi,woni,pobi"})
	@DisplayName("같은 이름이 두 번 이상 나오면 거부한다")
	void rejectDuplicateNames(String input) {
		assertThatThrownBy(() -> Race.from(input))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage("[ERROR] 자동차 이름은 중복될 수 없습니다.");
	}

	@ParameterizedTest
	@ValueSource(strings = {"pobi,abcdef", "pobi, woni", "po bi,woni"})
	@DisplayName("각 이름의 길이와 공백 규칙도 검증한다")
	void rejectInvalidIndividualName(String input) {
		assertInvalidInput(input);
	}

	@Test
	@DisplayName("조회한 이름 목록은 외부에서 변경할 수 없다")
	void protectCarNamesFromModification() {
		Race race = Race.from("pobi,woni");
		List<String> names = race.getCarNames();

		assertThatThrownBy(names::clear).isInstanceOf(UnsupportedOperationException.class);
		assertThat(race.getCarNames()).containsExactly("pobi", "woni");
	}

	private void assertInvalidInput(String input) {
		assertThatThrownBy(() -> Race.from(input))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageStartingWith("[ERROR]");
	}
}
