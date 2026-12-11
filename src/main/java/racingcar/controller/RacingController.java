package racingcar.controller;

import racingcar.domain.AttemptCount;
import racingcar.domain.Race;
import racingcar.generator.NumberGenerator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
	private final InputView inputView;
	private final OutputView outputView;
	private final NumberGenerator numberGenerator;

	public RacingController(InputView inputView, OutputView outputView, NumberGenerator numberGenerator) {
		this.inputView = inputView;
		this.outputView = outputView;
		this.numberGenerator = numberGenerator;
	}

	public void run() {
		Race race = readRace();
		AttemptCount attemptCount = readAttemptCount();
		playRace(race, attemptCount);
		outputView.printWinners(race.getWinnerNames());
	}

	private void playRace(Race race, AttemptCount attemptCount) {
		outputView.printRaceStart();
		for (int round = 0; round < attemptCount.getCount(); round++) {
			race.moveRound(numberGenerator);
			outputView.printRoundResult(race);
		}
	}

	private Race readRace() {
		while (true) {
			outputView.printCarNamesPrompt();
			String input = inputView.readCarNames();
			try {
				return Race.from(input);
			} catch (IllegalArgumentException exception) {
				outputView.printError(exception.getMessage());
			}
		}
	}

	private AttemptCount readAttemptCount() {
		while (true) {
			outputView.printAttemptCountPrompt();
			String input = inputView.readAttemptCount();
			try {
				return AttemptCount.from(input);
			} catch (IllegalArgumentException exception) {
				outputView.printError(exception.getMessage());
			}
		}
	}
}
