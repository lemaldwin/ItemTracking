package rslack.tracker.enums;

public enum ProcessCodes {
    ADD_ITEM ("01"),
    UPDATE_ITEM("02"),
    DELETE_ITEM("03"),
    GET_ITEM("04"),
    UNKNOWN("99");

    private final String code;

    ProcessCodes(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
