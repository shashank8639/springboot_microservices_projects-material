package com.example.aopbank.dto;

import java.math.BigDecimal;

public record TransferReceipt(
        long fromAccountId,
        long toAccountId,
        BigDecimal amount,
        String status
) {
}
