package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.domain.dto.CarStatus;
import racingcar.domain.dto.RacingWinner;

class OutputViewTest {
    private final PrintStream originalOut = System.out;
    private final OutputView outputView = new OutputView();
    private ByteArrayOutputStream out;

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void 위치만큼_하이픈을_출력한다() {
        outputView.printCarStatus(CarStatus.of("pobi", 2));

        assertThat(out.toString()).isEqualTo("pobi : --" + System.lineSeparator());
    }

    @Test
    void 위치가_0이면_하이픈_없이_출력한다() {
        outputView.printCarStatus(CarStatus.of("woni", 0));

        assertThat(out.toString()).isEqualTo("woni : " + System.lineSeparator());
    }

    @Test
    void 단독_우승자를_출력한다() {
        outputView.printRacingWinner(RacingWinner.of(Arrays.asList("pobi")));

        assertThat(out.toString()).isEqualTo("최종 우승자 : pobi" + System.lineSeparator());
    }

    @Test
    void 공동_우승자는_쉼표와_공백으로_구분해_출력한다() {
        outputView.printRacingWinner(RacingWinner.of(Arrays.asList("pobi", "jun")));

        assertThat(out.toString()).isEqualTo("최종 우승자 : pobi, jun" + System.lineSeparator());
    }
}