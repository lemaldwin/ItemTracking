package rslack.tracker.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import rslack.tracker.dto.response.ApiResponse;
import rslack.tracker.enums.ProcessCodes;
import rslack.tracker.enums.ResultCodes;
import rslack.tracker.exception.GenericException;
import rslack.tracker.exception.ItemNotFoundException;

import static rslack.tracker.util.ResponseBuilder.buildResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception ex) {
        ApiResponse<Void> response = buildResponse(null, ResultCodes.GENERIC_FAILED, ProcessCodes.UNKNOWN);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @ExceptionHandler(GenericException.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(GenericException ex) {
        ApiResponse<Void> response = buildResponse(null, ex.getResult(), ex.getProcess(), ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleItemNotFound(ItemNotFoundException itemNotFoundException) {
        ApiResponse<Void> response = buildResponse(null, itemNotFoundException.getResult(), itemNotFoundException.getProcess(), itemNotFoundException.getMessage());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
