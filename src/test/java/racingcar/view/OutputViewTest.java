package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import racingcar.domain.Race;

class OutputViewTest {
	private static final String NEW_LINE = System.lineSeparator();

	private PrintStream originalOut;
	private PrintStream testOut;
	private ByteArrayOutputStream capturedOutput;
	private OutputView outputView;

	@BeforeEach
	void setUp() throws Exception {
		originalOut = System.out;
		capturedOutput = new ByteArrayOutputStream();
		testOut = new PrintStream(capturedOutput, true, "UTF-8");
		System.setOut(testOut);
		outputView = new OutputView();
	}

	@AfterEach
	void tearDown() {
		System.setOut(originalOut);
		testOut.close();
	}

	@Test
	@DisplayName("실행 결과 제목 앞에는 빈 줄을 두고 제목 바로 다음 줄에 결과를 출력할 수 있다")
	void printRaceStartWithLeadingBlankLine() throws Exception {
		outputView.printRaceStart();

		assertThat(getOutput()).isEqualTo(NEW_LINE + "실행 결과" + NEW_LINE);
	}

	@Test
	@DisplayName("위치가 0이면 콜론 뒤 공백은 유지하고 하이픈은 출력하지 않는다")
	void printZeroPosition() throws Exception {
		Race race = Race.from("pobi");

		outputView.printRoundResult(race);

		assertThat(getOutput()).isEqualTo("pobi : " + NEW_LINE + NEW_LINE);
	}

	@Test
	@DisplayName("입력 순서대로 이름과 현재 위치를 출력하고 라운드 뒤에 빈 줄을 둔다")
	void printMixedPositionsInInputOrder() throws Exception {
		Race race = Race.from("woni,pobi,jun");
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3, 9));
		race.moveRound(() -> numbers.remove(0));
		race.moveRound(() -> 4);

		outputView.printRoundResult(race);

		String expected = String.join(NEW_LINE, "woni : --", "pobi : -", "jun : --", "") + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected);
	}

	@Test
	@DisplayName("제목과 연속된 두 라운드의 빈 줄과 누적 위치를 정확히 출력한다")
	void separateConsecutiveRoundsWithBlankLine() throws Exception {
		Race race = Race.from("pobi,woni");
		List<Integer> numbers = new ArrayList<>(Arrays.asList(4, 3, 3, 4));
		outputView.printRaceStart();
		race.moveRound(() -> numbers.remove(0));
		outputView.printRoundResult(race);
		race.moveRound(() -> numbers.remove(0));
		outputView.printRoundResult(race);

		String expected = String.join(NEW_LINE, "", "실행 결과", "pobi : -", "woni : ", "",
			"pobi : -", "woni : -", "") + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected);
	}

	@Test
	@DisplayName("단독 우승자는 구분자나 여분 공백 없이 출력하고 줄바꿈한다")
	void printSingleWinner() throws Exception {
		outputView.printWinners(Arrays.asList("pobi"));

		assertThat(getOutput()).isEqualTo("최종 우승자 : pobi" + NEW_LINE);
	}

	@Test
	@DisplayName("공동 우승자는 전달받은 순서대로 쉼표와 공백 하나로 연결한다")
	void printJointWinnersInOrder() throws Exception {
		outputView.printWinners(Arrays.asList("zeta", "pobi", "alpha"));

		assertThat(getOutput()).isEqualTo("최종 우승자 : zeta, pobi, alpha" + NEW_LINE);
	}

	@Test
	@DisplayName("마지막 라운드와 최종 우승자 사이에는 빈 줄 하나만 둔다")
	void separateLastRoundAndWinnersWithOneBlankLine() throws Exception {
		Race race = Race.from("pobi,woni");
		race.moveRound(() -> 3);

		outputView.printRoundResult(race);
		outputView.printWinners(race.getWinnerNames());

		String expected = String.join(NEW_LINE, "pobi : ", "woni : ", "",
			"최종 우승자 : pobi, woni") + NEW_LINE;
		assertThat(getOutput()).isEqualTo(expected);
	}

	private String getOutput() throws Exception {
		return capturedOutput.toString("UTF-8");
	}
}
