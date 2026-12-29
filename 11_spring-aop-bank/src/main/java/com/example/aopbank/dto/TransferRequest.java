package com.example.aopbank.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

// simulateFailure is only for illustrating rollback in a local classroom.
public record TransferRequest(
        @Positive long fromAccountId,
        @Positive long toAccountId,
        @NotNull @DecimalMin("0.01") @Digits(integer = 13, fraction = 2) BigDecimal amount,
        boolean simulateFailure
) {
}
