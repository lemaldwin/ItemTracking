package rslack.tracker.exception;

import lombok.Getter;
import rslack.tracker.enums.ProcessCodes;
import rslack.tracker.enums.ResultCodes;

@Getter
public class GenericException extends Exception {

    private final ResultCodes result;
    private final ProcessCodes process;
    private final String message;
    private final Exception exception;

    public GenericException(ResultCodes result) {
        super();
        this.result = result;
        this.process = ProcessCodes.UNKNOWN;
        this.message = result.getMessage();
        this.exception = null;
    }

    public GenericException(ResultCodes result, String message) {
        super();
        this.result = result;
        this.process = ProcessCodes.UNKNOWN;
        this.message = message;
        this.exception = null;
    }

    public GenericException(ResultCodes result, String message, Exception ex) {
        super();
        this.result = result;
        this.process = ProcessCodes.UNKNOWN;
        this.message = message;
        this.exception = ex;
    }
}
