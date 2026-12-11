package racingcar.domain;

public class AttemptCount {
	private static final int MIN_COUNT = 1;

	private final int count;

	private AttemptCount(int count) {
		validatePositive(count);
		this.count = count;
	}

	public static AttemptCount from(String input) {
		validateFormat(input);
		return new AttemptCount(parseCount(input));
	}

	public int getCount() {
		return count;
	}

	private static void validateFormat(String input) {
		if (input == null || !input.matches("[0-9]+")) {
			throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자여야 합니다.");
		}
	}

	private static int parseCount(String input) {
		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException exception) {
			throw new IllegalArgumentException(
				"[ERROR] 시도 횟수는 " + Integer.MAX_VALUE + " 이하여야 합니다.");
		}
	}

	private static void validatePositive(int count) {
		if (count < MIN_COUNT) {
			throw new IllegalArgumentException("[ERROR] 시도 횟수는 1 이상이어야 합니다.");
		}
	}
}
