package christmas.exception;

public enum ErrorMessage {
    INVALID_DAY_RANGE("유효하지 않은 날짜입니다. 다시 입력해 주세요.");

    private final static String PREFIX = "[ERROR] ";

    private final String message;

    ErrorMessage(String message) {

        this.message = message;
    }

    public String getMessage() {
        return PREFIX + message;
    }
}
