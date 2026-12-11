package racingcar.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import racingcar.generator.NumberGenerator;

public class Race {
	private static final String NAME_DELIMITER = ",";

	private final List<Car> cars;

	private Race(List<Car> cars) {
		this.cars = Collections.unmodifiableList(new ArrayList<>(cars));
	}

	public static Race from(String input) {
		validateInput(input);
		List<String> names = Arrays.asList(input.split(NAME_DELIMITER, -1));
		List<Car> cars = createCars(names);
		validateDuplicateNames(names);
		return new Race(cars);
	}

	public List<String> getCarNames() {
		List<String> names = cars.stream()
			.map(Car::getName)
			.collect(Collectors.toList());
		return Collections.unmodifiableList(names);
	}

	public void moveRound(NumberGenerator numberGenerator) {
		for (Car car : cars) {
			car.move(numberGenerator.generate());
		}
	}

	public List<Integer> getCarPositions() {
		List<Integer> positions = cars.stream()
			.map(Car::getPosition)
			.collect(Collectors.toList());
		return Collections.unmodifiableList(positions);
	}

	public List<String> getWinnerNames() {
		int maxPosition = findMaxPosition();
		List<String> winners = cars.stream()
			.filter(car -> car.getPosition() == maxPosition)
			.map(Car::getName)
			.collect(Collectors.toList());
		return Collections.unmodifiableList(winners);
	}

	private int findMaxPosition() {
		return cars.stream()
			.mapToInt(Car::getPosition)
			.max()
			.getAsInt();
	}

	private static void validateInput(String input) {
		if (input == null) {
			throw new IllegalArgumentException("[ERROR] 자동차 이름을 입력해야 합니다.");
		}
	}

	private static List<Car> createCars(List<String> names) {
		return names.stream()
			.map(Car::new)
			.collect(Collectors.toList());
	}

	private static void validateDuplicateNames(List<String> names) {
		if (new HashSet<>(names).size() != names.size()) {
			throw new IllegalArgumentException("[ERROR] 자동차 이름은 중복될 수 없습니다.");
		}
	}
}
