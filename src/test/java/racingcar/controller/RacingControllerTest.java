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
	@DisplayName("정상 이름이면 안내를 한 번 출력하고 입력을 마친다")
	void acceptValidNames() throws Exception {
		runApplication("pobi,woni");

		assertThat(output()).isEqualTo(PROMPT + NEW_LINE);
	}

	@ParameterizedTest(name = "{index}: 입력=[{0}]")
	@MethodSource("invalidNames")
	@DisplayName("잘못된 이름이면 오류를 출력하고 정상 이름을 다시 입력받는다")
	void retryAfterInvalidNames(String invalidInput, String errorMessage) throws Exception {
		runApplication(invalidInput, "pobi,woni");

		assertThat(output()).isEqualTo(PROMPT + NEW_LINE + errorMessage + NEW_LINE + PROMPT + NEW_LINE);
	}

	@Test
	@DisplayName("오류가 연속 발생해도 정상 입력까지 반복한다")
	void retryAfterMultipleErrors() throws Exception {
		runApplication("pobi,pobi", "pobi,", "pobi,woni");

		String expected = String.join(NEW_LINE, PROMPT,
			"[ERROR] 자동차 이름은 중복될 수 없습니다.", PROMPT,
			"[ERROR] 자동차 이름은 비어 있을 수 없습니다.", PROMPT) + NEW_LINE;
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
}
