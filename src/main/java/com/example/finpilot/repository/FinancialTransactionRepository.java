
package com.example.finpilot.repository;

import com.example.finpilot.entity.FinancialTransaction;
import com.example.finpilot.entity.TransactionCategory;
import com.example.finpilot.entity.TransactionType;
import com.example.finpilot.repository.projection.MonthlySummaryProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public interface FinancialTransactionRepository
        extends JpaRepository<FinancialTransaction, Long>,
        JpaSpecificationExecutor<FinancialTransaction> {


    Page<FinancialTransaction> findByAccountId(
            Long accountId,
            Pageable pageable
    );

    Page<FinancialTransaction> findByAccountIdAndType(
            Long accountId,
            TransactionType type,
            Pageable pageable
    );


    @Query(value = """
    SELECT
        COALESCE(
            SUM(CASE WHEN type = 'CREDIT' THEN amount ELSE 0 END),
            0
        ) AS totalIncome,

        COALESCE(
            SUM(CASE WHEN type = 'DEBIT' THEN amount ELSE 0 END),
            0
        ) AS totalExpenses

    FROM financial_transactions
    WHERE account_id = :accountId
      AND transaction_date >= :startDate
      AND transaction_date < :endDate
    """, nativeQuery = true)
    MonthlySummaryProjection getMonthlySummary(
            @Param("accountId") Long accountId,
            @Param("startDate") Instant startDate,
            @Param("endDate") Instant endDate
    );

}
