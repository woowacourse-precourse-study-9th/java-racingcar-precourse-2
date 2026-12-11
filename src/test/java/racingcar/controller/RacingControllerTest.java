package racingcar.controller;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import racingcar.Application;

class RacingControllerTest {
	private static final String PROMPT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
	private static final String COUNT_PROMPT = "시도할 회수는 몇회인가요?";
	private static final String NEW_LINE = System.lineSeparator();

	private InputStream originalIn;
	private PrintStream originalOut;
	private ByteArrayOutputStream capturedOutput;
	private PrintStream testOut;

	@BeforeEach
	void setUp() throws Exception {
		originalIn = System.in;
		originalOut = System.out;
		capturedOutput = new ByteArrayOutputStream();
		testOut = new PrintStream(capturedOutput, true, "UTF-8");
		System.setOut(testOut);
	}

	@AfterEach
	void tearDown() {
		System.setIn(originalIn);
		System.setOut(originalOut);
		testOut.close();
	}

	@Test
	@DisplayName("정상 이름과 횟수이면 각 안내를 한 번 출력하고 입력을 마친다")
	void acceptValidNames() throws Exception {
		runApplication("pobi,woni", "5");

		assertThat(output()).isEqualTo(PROMPT + NEW_LINE + COUNT_PROMPT + NEW_LINE);
	}

	@ParameterizedTest(name = "{index}: 입력=[{0}]")
	@MethodSource("invalidNames")
	@DisplayName("잘못된 이름이면 오류를 출력하고 정상 이름을 다시 입력받는다")
	void retryAfterInvalidNames(String invalidInput, String errorMessage) throws Exception {
		runApplication(invalidInput, "pobi,woni", "5");

		String expected = String.join(NEW_LINE, PROMPT, errorMessage, PROMPT, COUNT_PROMPT) + NEW_LINE;
		assertThat(output()).isEqualTo(expected);
	}

	@Test
	@DisplayName("오류가 연속 발생해도 정상 입력까지 반복한다")
	void retryAfterMultipleErrors() throws Exception {
		runApplication("pobi,pobi", "pobi,", "pobi,woni", "5");

		String expected = String.join(NEW_LINE, PROMPT,
			"[ERROR] 자동차 이름은 중복될 수 없습니다.", PROMPT,
			"[ERROR] 자동차 이름은 비어 있을 수 없습니다.", PROMPT, COUNT_PROMPT) + NEW_LINE;
		assertThat(output()).isEqualTo(expected);
	}

	@ParameterizedTest(name = "{index}: 횟수=[{0}]")
	@MethodSource("invalidCounts")
	@DisplayName("횟수가 잘못되면 이름은 다시 묻지 않고 횟수만 재입력받는다")
	void retryOnlyAttemptCount(String invalidInput, String errorMessage) throws Exception {
		runApplication("pobi,woni", invalidInput, "5");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT,
			errorMessage, COUNT_PROMPT) + NEW_LINE;
		assertThat(output()).isEqualTo(expected);
	}

	@Test
	@DisplayName("횟수 오류가 연속 발생해도 자동차 이름을 다시 입력받지 않는다")
	void retryAttemptCountAfterMultipleErrors() throws Exception {
		runApplication("pobi,woni", "abc", "0", "5");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT,
			"[ERROR] 시도 횟수는 숫자여야 합니다.", COUNT_PROMPT,
			"[ERROR] 시도 횟수는 1 이상이어야 합니다.", COUNT_PROMPT) + NEW_LINE;
		assertThat(output()).isEqualTo(expected);
	}

	@Test
	@DisplayName("이름 오류를 해결한 뒤 횟수가 잘못되면 횟수만 다시 묻는다")
	void recoverNameAndCountSeparately() throws Exception {
		runApplication("pobi,pobi", "pobi,woni", "0", "5");

		String expected = String.join(NEW_LINE, PROMPT,
			"[ERROR] 자동차 이름은 중복될 수 없습니다.", PROMPT, COUNT_PROMPT,
			"[ERROR] 시도 횟수는 1 이상이어야 합니다.", COUNT_PROMPT) + NEW_LINE;
		assertThat(output()).isEqualTo(expected);
	}

	private void runApplication(String... inputs) {
		byte[] input = String.join("\n", inputs).getBytes(StandardCharsets.UTF_8);
		System.setIn(new ByteArrayInputStream(input));
		Application.main(new String[0]);
	}

	private String output() throws Exception {
		return capturedOutput.toString("UTF-8");
	}

	static Stream<Arguments> invalidNames() {
		return Stream.of(
			Arguments.of("pobi,abcdef", "[ERROR] 자동차 이름은 5자 이하여야 합니다."),
			Arguments.of("pobi,pobi", "[ERROR] 자동차 이름은 중복될 수 없습니다."),
			Arguments.of("", "[ERROR] 자동차 이름은 비어 있을 수 없습니다."),
			Arguments.of(",pobi", "[ERROR] 자동차 이름은 비어 있을 수 없습니다."),
			Arguments.of("pobi,", "[ERROR] 자동차 이름은 비어 있을 수 없습니다."),
			Arguments.of("pobi,,woni", "[ERROR] 자동차 이름은 비어 있을 수 없습니다."),
			Arguments.of("pobi, woni", "[ERROR] 자동차 이름에는 공백을 포함할 수 없습니다.")
		);
	}

	static Stream<Arguments> invalidCounts() {
		return Stream.of(
			Arguments.of("abc", "[ERROR] 시도 횟수는 숫자여야 합니다."),
			Arguments.of("0", "[ERROR] 시도 횟수는 1 이상이어야 합니다."),
			Arguments.of("-1", "[ERROR] 시도 횟수는 숫자여야 합니다."),
			Arguments.of("1.5", "[ERROR] 시도 횟수는 숫자여야 합니다."),
			Arguments.of(" 5", "[ERROR] 시도 횟수는 숫자여야 합니다."),
			Arguments.of("", "[ERROR] 시도 횟수는 숫자여야 합니다."),
			Arguments.of("+1", "[ERROR] 시도 횟수는 숫자여야 합니다."),
			Arguments.of("2147483648", "[ERROR] 시도 횟수는 2147483647 이하여야 합니다.")
		);
	}
}
