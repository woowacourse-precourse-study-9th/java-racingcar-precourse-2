package racingcar.view;

public class InputValidator {

    private InputValidator() {
    }

    public static void validateNullOrEmpty(String input){
        if(input == null || input.trim().isEmpty()){
            throw new IllegalArgumentException("[ERROR] 입력값이 null이거나 빈값입니다.");
        }
    }

    public static void validateIsNumeric(String input){
        for(char c : input.toCharArray()){
            if(c < '0' || '9' < c){
                throw new IllegalArgumentException("[ERROR] 입력값이 숫자가 아닙니다.");
            }
        }
    }

    public static void validateParseInt(String input){
        validateIsNumeric(input);

        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력한 숫자가 범위를 벗어났습니다.");
        }
    }
}