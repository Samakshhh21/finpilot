package com.example.finpilot.repository;

import com.example.finpilot.entity.FinancialTransaction;
import com.example.finpilot.entity.TransactionCategory;
import com.example.finpilot.entity.TransactionType;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.Instant;

public class FinancialTransactionSpecification {

    public static Specification<FinancialTransaction> search(
            Long accountId,
            TransactionType type,
            TransactionCategory category,
            Instant fromDate,
            Instant toDate,
            BigDecimal minAmount,
            BigDecimal maxAmount
    ) {
        return (root, query, criteriaBuilder) -> {

            var predicates = criteriaBuilder.conjunction();

            predicates.getExpressions().add(
                    criteriaBuilder.equal(
                            root.get("account").get("id"),
                            accountId
                    )
            );

            if (type != null) {
                predicates.getExpressions().add(
                        criteriaBuilder.equal(root.get("type"), type)
                );
            }

            if (category != null) {
                predicates.getExpressions().add(
                        criteriaBuilder.equal(root.get("category"), category)
                );
            }

            if (fromDate != null) {
                predicates.getExpressions().add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("transactionDate"), fromDate
                        )
                );
            }

            if (toDate != null) {
                predicates.getExpressions().add(
                        criteriaBuilder.lessThan(
                                root.get("transactionDate"), toDate
                        )
                );
            }

            if (minAmount != null) {
                predicates.getExpressions().add(
                        criteriaBuilder.greaterThanOrEqualTo(
                                root.get("amount"), minAmount
                        )
                );
            }

            if (maxAmount != null) {
                predicates.getExpressions().add(
                        criteriaBuilder.lessThanOrEqualTo(
                                root.get("amount"), maxAmount
                        )
                );
            }

            query.orderBy(
                    criteriaBuilder.desc(root.get("transactionDate"))
            );

            return predicates;
        };
    }
}