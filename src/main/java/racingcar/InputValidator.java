package racingcar;

public class InputValidator {
    public static void validateNullOrEmpty(String input){
        if(input == null || input.trim().isEmpty()){
            throw new IllegalArgumentException("[ERROR] 입력값이 null이거나 빈값입니다.");
        }
    }
}
