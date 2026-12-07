package rslack.tracker.enums;

public enum ResultCodes {
    SUCCESS("00","SUCCESS","Request processed successfully"),
    DRY_RUN("01","SUCCESS","Request processed successfully"),
    DB_CONNECTION_ISSUE("11","FAILED","Failed to process request"),
    DB_READ_FAILED("12","FAILED","Failed to process request"),
    DB_WRITE_FAILED("13","FAILED","Failed to process request"),
    FAILED("90","FAILED","Failed to process request"),
    GENERIC_FAILED("99","FAILED","Generic response");

    private final String code;
    private final String status;
    private final String message;

    ResultCodes(String code, String status, String message) {
        this.code = code;
        this.status = status;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
