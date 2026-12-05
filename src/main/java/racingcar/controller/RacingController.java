package racingcar.controller;

import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {
    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    public void run(){
        List<String> cars= readCarNames();
    }

    private List<String> readCarNames() {
        return inputView.readCarNames();
    }
}
