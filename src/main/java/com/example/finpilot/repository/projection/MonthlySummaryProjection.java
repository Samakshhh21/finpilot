package com.example.finpilot.repository.projection;

import java.math.BigDecimal;

public interface MonthlySummaryProjection {

    BigDecimal getTotalIncome();

    BigDecimal getTotalExpenses();
}