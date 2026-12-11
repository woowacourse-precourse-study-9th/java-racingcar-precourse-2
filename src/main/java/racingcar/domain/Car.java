package racingcar.domain;

public class Car {
	private static final int MAX_NAME_LENGTH = 5;
	private static final int MOVE_THRESHOLD = 4;

	private final String name;
	private int position = 0;

	public Car(String name) {
		validateName(name);
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public int getPosition() {
		return position;
	}

	public void move(int randomNumber) {
		if (randomNumber >= MOVE_THRESHOLD) {
			position++;
		}
	}

	private void validateName(String name) {
		if (name == null || name.isEmpty()) {
			throw new IllegalArgumentException("[ERROR] 자동차 이름은 비어 있을 수 없습니다.");
		}
		if (name.length() > MAX_NAME_LENGTH) {
			throw new IllegalArgumentException("[ERROR] 자동차 이름은 5자 이하여야 합니다.");
		}
		if (name.chars().anyMatch(this::isWhitespace)) {
			throw new IllegalArgumentException("[ERROR] 자동차 이름에는 공백을 포함할 수 없습니다.");
		}
	}

	private boolean isWhitespace(int character) {
		return Character.isWhitespace(character) || Character.isSpaceChar(character);
	}
}
