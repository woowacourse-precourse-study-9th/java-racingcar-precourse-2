package racingcar.exception.handler;

import racingcar.view.OutputView;

import java.util.function.Supplier;

public class RetryHandler {

    private OutputView outputView = new OutputView();

    public <T> T getOrRetry(Supplier<T> supplier){

        while(true){
            try {
                return supplier.get();
            } catch (IllegalArgumentException e){
                outputView.printException(e);
            } finally {
                outputView.newLine();
            }

        }
    }

}
