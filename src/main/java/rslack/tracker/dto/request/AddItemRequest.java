package rslack.tracker.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record AddItemRequest (
        @NotBlank
        @Size (max = 100, message = "Name must not exceed 100 characters")
        @Pattern(regexp = "^[A-Za-z0-9 \\-]+$", message = "name must contain only letters, digits, spaces or hyphens")
        String name,

        @NotBlank
        @Pattern(regexp = "^[A-Za-z ]+$", message = "type must contain only letters")
        String type,

        @NotNull
        @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
        @Digits(integer = 10, fraction = 2, message = "Invalid monetary format")
        BigDecimal price) {}
