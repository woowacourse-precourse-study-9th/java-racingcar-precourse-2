package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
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

	@Test
	@DisplayName("자동차의 최초 위치는 0이다")
	void startAtZero() {
		Car car = new Car("pobi");

		assertThat(car.getPosition()).isZero();
	}

	@ParameterizedTest(name = "숫자 {0}이면 정지")
	@ValueSource(ints = {0, 1, 2, 3})
	@DisplayName("경계값 3을 포함해 0~3이면 위치를 유지한다")
	void stayBelowMoveThreshold(int randomNumber) {
		Car car = new Car("pobi");

		car.move(randomNumber);

		assertThat(car.getPosition()).isZero();
	}

	@ParameterizedTest(name = "숫자 {0}이면 한 칸 전진")
	@ValueSource(ints = {4, 5, 6, 7, 8, 9})
	@DisplayName("경계값 4를 포함해 4~9이면 정확히 한 칸 전진한다")
	void moveAtOrAboveThreshold(int randomNumber) {
		Car car = new Car("pobi");

		car.move(randomNumber);

		assertThat(car.getPosition()).isEqualTo(1);
	}

	@Test
	@DisplayName("전진할 때마다 위치가 한 칸씩 누적된다")
	void accumulatePosition() {
		Car car = new Car("pobi");

		car.move(4);
		car.move(9);

		assertThat(car.getPosition()).isEqualTo(2);
	}

	@Test
	@DisplayName("이미 전진한 자동차가 정지하면 현재 위치를 유지한다")
	void preservePositionWhenStoppedAfterMoving() {
		Car car = new Car("pobi");
		car.move(4);

		car.move(3);

		assertThat(car.getPosition()).isEqualTo(1);
	}

	private void assertInvalidName(String name) {
		assertThatThrownBy(() -> new Car(name))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessageStartingWith("[ERROR]");
	}
}
