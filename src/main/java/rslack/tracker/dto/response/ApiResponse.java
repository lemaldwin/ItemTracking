package rslack.tracker.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T> (
        String status,
        String traceId,
        String code,
        String message,
        T data
) {}
