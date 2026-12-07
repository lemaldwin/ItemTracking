package rslack.tracker.util;

import org.slf4j.MDC;
import rslack.tracker.dto.response.ApiResponse;
import rslack.tracker.enums.ProcessCodes;
import rslack.tracker.enums.ResultCodes;

public class ResponseBuilder {
    public static <T> ApiResponse<T> buildResponse(T data, ResultCodes resultCode, ProcessCodes process) {
        return new ApiResponse<>(resultCode.getStatus(),
                MDC.get("traceId"),
                "IT-"+process.getCode()+resultCode.getCode(),
                resultCode.getMessage(),
                data);
    }

    public static <T> ApiResponse<T> buildResponse(T data, ResultCodes resultCode, ProcessCodes process, String message) {
        return new ApiResponse<>(resultCode.getStatus(),
                MDC.get("traceId"),
                "IT-"+process.getCode()+resultCode.getCode(),
                message,
                data);
    }
}
