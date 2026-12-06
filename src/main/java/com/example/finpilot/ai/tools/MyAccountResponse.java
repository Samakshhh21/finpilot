package com.example.finpilot.ai.tools;

import java.math.BigDecimal;

public record MyAccountResponse(
        String accountNumber,
        BigDecimal balance,
        String currency,
        String status
) {
}