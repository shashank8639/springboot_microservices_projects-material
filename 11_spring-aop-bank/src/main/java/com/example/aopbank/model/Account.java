package com.example.aopbank.model;

import java.math.BigDecimal;

public record Account(long id, String holderName, BigDecimal balance) {
}
