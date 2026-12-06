package com.example.finpilot.ai.tools;

import com.example.finpilot.entity.Account;
import com.example.finpilot.repository.AccountRepository;
import org.springframework.ai.tool.annotation.Tool;

import java.util.List;

public class FinancialTools {

    private final AccountRepository accountRepository;
    private final Long authenticatedUserId;

    public FinancialTools(
            AccountRepository accountRepository,
            Long authenticatedUserId) {
        this.accountRepository = accountRepository;
        this.authenticatedUserId = authenticatedUserId;
    }

    @Tool(description = "Get all bank accounts belonging to the authenticated user, including their balances, currencies and statuses.")
    public List<MyAccountResponse> getMyAccounts() {

        List<Account> accounts =
                accountRepository.findAllByUser_Id(authenticatedUserId);

        return accounts.stream()
                .map(account -> new MyAccountResponse(
                        maskAccountNumber(account.getAccountNumber()),
                        account.getBalance(),
                        account.getCurrency(),
                        account.getStatus().name()
                ))
                .toList();
    }

    private String maskAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() <= 4) {
            return "****";
        }

        return "****" +
                accountNumber.substring(accountNumber.length() - 4);
    }
}