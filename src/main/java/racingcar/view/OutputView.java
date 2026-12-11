package racingcar.view;

import java.util.List;

import racingcar.domain.Race;

public class OutputView {
	public void printCarNamesPrompt() {
		System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
	}

	public void printAttemptCountPrompt() {
		System.out.println("시도할 회수는 몇회인가요?");
	}

	public void printError(String message) {
		System.out.println(message);
	}

	public void printRaceStart() {
		System.out.println();
		System.out.println("실행 결과");
	}

	public void printRoundResult(Race race) {
		List<String> names = race.getCarNames();
		List<Integer> positions = race.getCarPositions();
		for (int index = 0; index < names.size(); index++) {
			System.out.println(names.get(index) + " : " + formatPosition(positions.get(index)));
		}
		System.out.println();
	}

	public void printWinners(List<String> winnerNames) {
		System.out.println("최종 우승자 : " + String.join(", ", winnerNames));
	}

	private String formatPosition(int position) {
		StringBuilder marks = new StringBuilder();
		for (int step = 0; step < position; step++) {
			marks.append("-");
		}
		return marks.toString();
	}
}
