package rslack.tracker.enums;

public enum ErrorCodes {
    SUCCESS(00,"SUCCESS","Request processed successfully"),
    DRY_RUN(01,"SUCCESS","Request processed successfully"),
    DB_CONNECTION_ISSUE(11,"FAILED","Failed to process request"),
    DB_OPERATION_FAILURE(12,"FAILED","Failed to process request"),
    FAILED(90,"FAILED","Failed to process request"),
    GENERIC_FAILED(99,"FAILED","Generic response");

    private final int code;
    private final String status;
    private final String message;

    ErrorCodes(int code, String status, String message) {
        this.code = code;
        this.status = status;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
