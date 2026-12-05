package rslack.tracker.enums;

public enum ProcessCodes {
    ADD_ITEM (01,""),
    UPDATE_ITEM(02,""),
    DELETE_ITEM(03,""),
    GET_ITEM(04,"");

    private final int code;
    private final String processName;

    ProcessCodes(int code, String processName) {
        this.code = code;
        this.processName = processName;
    }

    public int getCode() {
        return code;
    }

    public String getProcessName() {
        return processName;
    }
}
