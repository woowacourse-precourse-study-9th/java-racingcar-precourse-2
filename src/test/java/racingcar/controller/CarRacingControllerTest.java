package racingcar.controller;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import racingcar.Application;

class CarRacingControllerTest extends NsTest {

    @Test
    void 이름이_잘못되면_에러를_출력하고_이름부터_다시_입력받는다() {
        assertRandomNumberInRangeTest(() -> {
            run("pobi,javaji", "pobi,woni", "1");

            assertThat(output()).contains("[ERROR]", "최종 우승자 : pobi");
        }, 4, 3);
    }

    @Test
    void 시도_횟수가_잘못되면_에러를_출력하고_횟수만_다시_입력받는다() {
        assertRandomNumberInRangeTest(() -> {
            run("pobi,woni", "abc", "1");

            assertThat(output()).contains("[ERROR]", "최종 우승자 : pobi");
        }, 4, 3);
    }

    @Test
    void 시도_횟수만큼_라운드를_출력한다() {
        assertRandomNumberInRangeTest(() -> {
            run("pobi,woni", "2");

            assertThat(output()).contains("pobi : -", "pobi : --", "woni : ", "최종 우승자 : pobi");
        }, 4, 3, 4, 3);
    }

    @Override
    protected void runMain() {
        Application.main(new String[]{});
    }
}