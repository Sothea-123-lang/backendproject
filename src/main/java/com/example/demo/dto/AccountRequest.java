package com.example.demo.dto;

import java.math.BigDecimal;

public record AccountRequest(
        String accountName,
        BigDecimal balance
) {
}
