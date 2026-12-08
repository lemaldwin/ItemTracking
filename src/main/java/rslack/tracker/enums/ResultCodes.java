package rslack.tracker.enums;

import lombok.Getter;

@Getter
public enum ResultCodes {
    SUCCESS("00","SUCCESS","Request processed successfully"),
    DRY_RUN("01","SUCCESS","Request processed successfully"),
    ITEM_NOT_FOUND("02","SUCCESS", "Item not found"),
    INVALID_REQUEST("06","FAILED","Failed to process request"),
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

}
