package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import racingcar.generator.NumberGenerator;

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

	@Test
	@DisplayName("한 라운드에서 입력 순서대로 자동차마다 숫자를 정확히 한 번 생성한다")
	void generateOnceForEachCarInOrder() {
		Race race = Race.from("woni,pobi,jun");
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3, 9));
		NumberGenerator numberGenerator = () -> numbers.remove(0);

		race.moveRound(numberGenerator);

		assertThat(race.getCarNames()).containsExactly("woni", "pobi", "jun");
		assertThat(race.getCarPositions()).containsExactly(1, 0, 1);
		assertThat(numbers).isEmpty();
	}

	@Test
	@DisplayName("라운드마다 각 자동차의 숫자를 새로 생성하고 위치를 누적한다")
	void accumulatePositionsAcrossRounds() {
		Race race = Race.from("pobi,woni");
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3, 3, 9));
		NumberGenerator numberGenerator = () -> numbers.remove(0);

		race.moveRound(numberGenerator);
		assertThat(race.getCarPositions()).containsExactly(1, 0);
		race.moveRound(numberGenerator);

		assertThat(race.getCarPositions()).containsExactly(1, 1);
		assertThat(numbers).isEmpty();
	}

	@Test
	@DisplayName("모든 자동차가 정지 조건이면 각 위치는 0으로 유지된다")
	void keepAllCarsStopped() {
		Race race = Race.from("pobi,woni");
		List<Integer> numbers = new ArrayList<>(Arrays.asList(0, 3));

		race.moveRound(() -> numbers.remove(0));

		assertThat(race.getCarPositions()).containsExactly(0, 0);
		assertThat(numbers).isEmpty();
	}

	@Test
	@DisplayName("조회한 위치 목록은 변경할 수 없으며 조회 시점의 값을 유지한다")
	void protectPositionSnapshot() {
		Race race = Race.from("pobi,woni");
		List<Integer> positions = race.getCarPositions();

		race.moveRound(() -> 4);

		assertThatThrownBy(positions::clear).isInstanceOf(UnsupportedOperationException.class);
		assertThat(positions).containsExactly(0, 0);
		assertThat(race.getCarPositions()).containsExactly(1, 1);
	}

	private void assertInvalidInput(String input) {
		assertThatThrownBy(() -> Race.from(input))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageStartingWith("[ERROR]");
	}
}
