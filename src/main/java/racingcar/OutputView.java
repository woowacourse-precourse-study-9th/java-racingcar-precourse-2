package racingcar;

public class OutputView {
    public void printAskNameMessage(){
        println(OutputMessage.ASK_NAME_MESSAGE);
    }

    public void printAskTryCountMessage(){
        println(OutputMessage.ASK_TRY_COUNT_MESSAGE);
    }

    private void println(OutputMessage message){
        System.out.println(message.getMessage());
    }
}
