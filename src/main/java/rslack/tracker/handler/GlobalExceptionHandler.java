package rslack.tracker.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.HandlerMethod;
import rslack.tracker.annotation.ProcessCode;
import rslack.tracker.dto.response.ApiResponse;
import rslack.tracker.enums.ProcessCodes;
import rslack.tracker.enums.ResultCodes;
import rslack.tracker.exception.GenericException;

import static rslack.tracker.util.ResponseBuilder.buildResponse;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception ex, HandlerMethod handlerMethod) {
        log.error("Unhandled exception", ex);
        ApiResponse<Void> response = buildResponse(null, ResultCodes.GENERIC_FAILED, resolveProcess(handlerMethod));
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GenericException.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(GenericException ex, HandlerMethod handlerMethod) {
        ApiResponse<Void> response = buildResponse(null, ex.getResult(), resolveProcess(handlerMethod), ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @ExceptionHandler({
            HttpMessageNotReadableException.class,
            MethodArgumentNotValidException.class})
    public ResponseEntity<ApiResponse<Void>> handleInvalidRequest(Exception ex, HandlerMethod handlerMethod) {
        ApiResponse<Void> response = buildResponse(null, ResultCodes.INVALID_REQUEST, resolveProcess(handlerMethod));
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ErrorResponseException.class)
    public ResponseEntity<ApiResponse<Void>> handleSpringError(ErrorResponseException ex, HandlerMethod handlerMethod) {
        ApiResponse<Void> response = buildResponse(null, ResultCodes.GENERIC_FAILED, resolveProcess(handlerMethod));
        return new ResponseEntity<>(response, ex.getStatusCode());
    }

    private ProcessCodes resolveProcess(HandlerMethod handlerMethod) {
        if (handlerMethod == null) return ProcessCodes.UNKNOWN;
        ProcessCode annotation = handlerMethod.getMethodAnnotation(ProcessCode.class);
        return annotation != null ? annotation.value() : ProcessCodes.UNKNOWN;
    }

}
