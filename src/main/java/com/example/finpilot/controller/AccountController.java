
package com.example.finpilot.controller;

import com.example.finpilot.dto.request.AccountRequest;
import com.example.finpilot.dto.response.AccountDetailsResponse;
import com.example.finpilot.dto.response.AccountResponse;
import com.example.finpilot.entity.Account;
import com.example.finpilot.service.AccountService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(
            @Valid @RequestBody AccountRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        // Extract authenticated user's ID from JWT
        Long authenticatedUserId = Long.valueOf(jwt.getSubject());

        Account account = accountService.createAccount(
                authenticatedUserId,
                request.getCurrency()
        );

        AccountResponse response = new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCurrency(),
                account.getStatus(),
                account.getCreatedAt()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<AccountDetailsResponse> getAccountDetails(
            @PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt) {

        Long authenticatedUserId = Long.valueOf(jwt.getSubject());

        AccountDetailsResponse response =
                accountService.getAccountDetails(id, authenticatedUserId);

        return ResponseEntity.ok(response);
    }
}
