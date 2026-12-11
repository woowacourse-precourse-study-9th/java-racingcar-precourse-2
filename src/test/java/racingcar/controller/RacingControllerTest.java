package racingcar.controller;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import racingcar.Application;
import racingcar.generator.NumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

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
	@DisplayName("정상 입력이면 각 안내 후 지정된 횟수만큼 경주 결과를 출력한다")
	void acceptValidNames() throws Exception {
		runController("pobi,woni", "5");

		assertThat(getOutput()).isEqualTo(PROMPT + NEW_LINE + COUNT_PROMPT + NEW_LINE + createStoppedRaceOutput(5));
	}

	@ParameterizedTest(name = "{index}: 입력=[{0}]")
	@MethodSource("provideInvalidNames")
	@DisplayName("잘못된 이름이면 오류를 출력하고 정상 이름을 다시 입력받는다")
	void retryAfterInvalidNames(String invalidInput, String errorMessage) throws Exception {
		runController(invalidInput, "pobi,woni", "5");

		String expected = String.join(NEW_LINE, PROMPT, errorMessage, PROMPT, COUNT_PROMPT) + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected + createStoppedRaceOutput(5));
	}

	@Test
	@DisplayName("오류가 연속 발생해도 정상 입력까지 반복한다")
	void retryAfterMultipleErrors() throws Exception {
		runController("pobi,pobi", "pobi,", "pobi,woni", "5");

		String expected = String.join(NEW_LINE, PROMPT,
			"[ERROR] 자동차 이름은 중복될 수 없습니다.", PROMPT,
			"[ERROR] 자동차 이름은 비어 있을 수 없습니다.", PROMPT, COUNT_PROMPT) + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected + createStoppedRaceOutput(5));
	}

	@ParameterizedTest(name = "{index}: 횟수=[{0}]")
	@MethodSource("provideInvalidCounts")
	@DisplayName("횟수가 잘못되면 이름은 다시 묻지 않고 횟수만 재입력받는다")
	void retryOnlyAttemptCount(String invalidInput, String errorMessage) throws Exception {
		runController("pobi,woni", invalidInput, "5");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT,
			errorMessage, COUNT_PROMPT) + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected + createStoppedRaceOutput(5));
	}

	@Test
	@DisplayName("횟수 오류가 연속 발생해도 자동차 이름을 다시 입력받지 않는다")
	void retryAttemptCountAfterMultipleErrors() throws Exception {
		runController("pobi,woni", "abc", "0", "5");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT,
			"[ERROR] 시도 횟수는 숫자여야 합니다.", COUNT_PROMPT,
			"[ERROR] 시도 횟수는 1 이상이어야 합니다.", COUNT_PROMPT) + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected + createStoppedRaceOutput(5));
	}

	@Test
	@DisplayName("이름 오류를 해결한 뒤 횟수가 잘못되면 횟수만 다시 묻는다")
	void recoverNameAndCountSeparately() throws Exception {
		runController("pobi,pobi", "pobi,woni", "0", "5");

		String expected = String.join(NEW_LINE, PROMPT,
			"[ERROR] 자동차 이름은 중복될 수 없습니다.", PROMPT, COUNT_PROMPT,
			"[ERROR] 시도 횟수는 1 이상이어야 합니다.", COUNT_PROMPT) + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected + createStoppedRaceOutput(5));
	}

	@Test
	@DisplayName("횟수 1이면 자동차마다 한 번씩 이동하고 결과를 한 번 출력한다")
	void playExactlyOneRound() throws Exception {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3));

		runController(() -> numbers.remove(0), "pobi,woni", "1");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT, "", "실행 결과",
			"pobi : -", "woni : ", "", "최종 우승자 : pobi") + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected);
		assertThat(numbers).isEmpty();
	}

	@Test
	@DisplayName("입력 횟수 3만큼 같은 자동차들의 위치를 누적하고 매번 출력한다")
	void accumulatePositionsForThreeRounds() throws Exception {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3, 3, 4, 9, 0));

		runController(() -> numbers.remove(0), "pobi,woni", "3");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT, "", "실행 결과",
			"pobi : -", "woni : ", "", "pobi : -", "woni : -", "",
			"pobi : --", "woni : -", "", "최종 우승자 : pobi") + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected);
		assertThat(numbers).isEmpty();
	}

	@Test
	@DisplayName("Application은 실제 난수 생성기를 연결해 경주를 실행한다")
	void connectRandomGeneratorFromApplication() {
		assertRandomNumberInRangeTest(() -> {
			prepareInput("pobi,woni", "2");
			Application.main(new String[0]);

			String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT, "", "실행 결과",
				"pobi : -", "woni : ", "", "pobi : -", "woni : -", "",
				"최종 우승자 : pobi, woni") + NEW_LINE;
			assertThat(getOutput()).isEqualTo(expected);
		}, 4, 3, 3, 9);
	}

	@Test
	@DisplayName("최고 위치의 공동 우승자만 입력 순서대로 마지막에 한 번 출력한다")
	void printOnlyJointWinnersAfterLastRound() throws Exception {
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3, 9));

		runController(() -> numbers.remove(0), "zeta,pobi,alpha", "1");

		String expected = String.join(NEW_LINE, PROMPT, COUNT_PROMPT, "", "실행 결과",
			"zeta : -", "pobi : ", "alpha : -", "", "최종 우승자 : zeta, alpha") + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected);
		assertThat(numbers).isEmpty();
	}

	private void runController(String... inputs) {
		runController(() -> 3, inputs);
	}

	private void runController(NumberGenerator numberGenerator, String... inputs) {
		prepareInput(inputs);
		new RacingController(new InputView(), new OutputView(), numberGenerator).run();
	}

	private void prepareInput(String... inputs) {
		byte[] input = String.join("\n", inputs).getBytes(StandardCharsets.UTF_8);
		System.setIn(new ByteArrayInputStream(input));
	}

	private String getOutput() {
		return new String(capturedOutput.toByteArray(), StandardCharsets.UTF_8);
	}

	private String createStoppedRaceOutput(int rounds) {
		String round = "pobi : " + NEW_LINE + "woni : " + NEW_LINE + NEW_LINE;
		return NEW_LINE + "실행 결과" + NEW_LINE + String.join("", Collections.nCopies(rounds, round))
			+ "최종 우승자 : pobi, woni" + NEW_LINE;
	}

	static Stream<Arguments> provideInvalidNames() {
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

	static Stream<Arguments> provideInvalidCounts() {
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
