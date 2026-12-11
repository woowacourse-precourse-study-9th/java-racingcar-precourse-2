package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class AttemptCountTest {
	@ParameterizedTest
	@CsvSource({"1, 1", "5, 5", "2147483647, 2147483647"})
	@DisplayName("1 이상의 int 범위 정수를 변환하고 보관한다")
	void acceptPositiveCount(String input, int expected) {
		AttemptCount attemptCount = AttemptCount.from(input);

		assertThat(attemptCount.getCount()).isEqualTo(expected);
	}

	@Test
	@DisplayName("null 입력은 거부한다")
	void rejectNullInput() {
		assertInvalidInput(null, "[ERROR] 시도 횟수는 숫자여야 합니다.");
	}

	@Test
	@DisplayName("빈 입력은 거부한다")
	void rejectEmptyInput() {
		assertInvalidInput("", "[ERROR] 시도 횟수는 숫자여야 합니다.");
	}

	@ParameterizedTest
	@ValueSource(strings = {" ", " 1", "1 ", "1 2", "\t1", "1\n", "abc", "1a", "1.5", "-1", "+1", "１"})
	@DisplayName("공백과 문자, 소수, 부호, ASCII 이외의 숫자는 거부한다")
	void rejectInvalidFormat(String input) {
		assertInvalidInput(input, "[ERROR] 시도 횟수는 숫자여야 합니다.");
	}

	@ParameterizedTest
	@ValueSource(strings = {"0", "00"})
	@DisplayName("숫자로 변환한 값이 0이면 거부한다")
	void rejectZero(String input) {
		assertInvalidInput(input, "[ERROR] 시도 횟수는 1 이상이어야 합니다.");
	}

	@ParameterizedTest
	@ValueSource(strings = {"2147483648", "999999999999999999999999"})
	@DisplayName("int 최댓값을 초과하면 오류 메시지와 함께 거부한다")
	void rejectCountAboveIntegerRange(String input) {
		assertInvalidInput(input, "[ERROR] 시도 횟수는 2147483647 이하여야 합니다.");
	}

	private void assertInvalidInput(String input, String expectedMessage) {
		assertThatThrownBy(() -> AttemptCount.from(input))
			.isInstanceOf(IllegalArgumentException.class)
			.hasMessage(expectedMessage);
	}
}
