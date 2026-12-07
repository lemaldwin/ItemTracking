package rslack.tracker.enums;

import lombok.Getter;

@Getter
public enum ProcessCodes {
    ADD_ITEM ("01"),
    GET_ITEM("02"),
    GET_ALL_ITEM("03"),
    UPDATE_ITEM("04"),
    DELETE_ITEM("05"),
    UNKNOWN("99");

    private final String code;

    ProcessCodes(String code) {
        this.code = code;
    }

}
