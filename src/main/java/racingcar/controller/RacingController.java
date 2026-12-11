package racingcar.controller;

import racingcar.domain.AttemptCount;
import racingcar.domain.Race;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
	private final InputView inputView;
	private final OutputView outputView;

	public RacingController(InputView inputView, OutputView outputView) {
		this.inputView = inputView;
		this.outputView = outputView;
	}

	public void run() {
		Race race = readRace();
		AttemptCount attemptCount = readAttemptCount();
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
