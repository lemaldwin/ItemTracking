package rslack.tracker.exception;

import lombok.Getter;
import rslack.tracker.enums.ProcessCodes;
import rslack.tracker.enums.ResultCodes;

@Getter
public class ItemNotFoundException extends Exception {
    private final ResultCodes result;
    private final ProcessCodes process;
    private final String message;
    private final Exception exception;

    public ItemNotFoundException(ResultCodes result, ProcessCodes process) {
        super();
        this.result = result;
        this.process = process;
        this.message = result.getMessage();
        this.exception = null;
    }

    public ItemNotFoundException(ResultCodes result, ProcessCodes process, String message) {
        super();
        this.result = result;
        this.process = process;
        this.message = message;
        this.exception = null;
    }

    public ItemNotFoundException(ResultCodes result, ProcessCodes process, String message, Exception ex) {
        super();
        this.result = result;
        this.process = process;
        this.message = message;
        this.exception = ex;
    }
}
