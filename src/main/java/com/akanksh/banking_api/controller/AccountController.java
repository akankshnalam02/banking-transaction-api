package com.akanksh.banking_api.controller;

import com.akanksh.banking_api.model.Account;
import com.akanksh.banking_api.model.Transaction;
import com.akanksh.banking_api.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    // POST /api/accounts
    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(
            @RequestBody Account account) {
        Account saved = service.createAccount(account);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // GET /api/accounts
    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(service.getAllAccounts());
    }

    // GET /api/accounts/1
    @GetMapping("/accounts/{id}")
    public ResponseEntity<Account> getAccountById(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // POST /api/accounts/1/deposit?amount=5000
    @PostMapping("/accounts/{id}/deposit")
    public ResponseEntity<Account> deposit(
            @PathVariable Long id,
            @RequestParam double amount) {
        return ResponseEntity.ok(service.deposit(id, amount));
    }

    // POST /api/accounts/1/withdraw?amount=2000
    @PostMapping("/accounts/{id}/withdraw")
    public ResponseEntity<Account> withdraw(
            @PathVariable Long id,
            @RequestParam double amount) {
        return ResponseEntity.ok(service.withdraw(id, amount));
    }

    // POST /api/transfer?fromId=1&toId=2&amount=3000
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam double amount) {
        return ResponseEntity.ok(
                service.transfer(fromId, toId, amount));
    }

    // GET /api/transactions/1
    @GetMapping("/transactions/{accountId}")
    public ResponseEntity<List<Transaction>> getHistory(
            @PathVariable Long accountId) {
        return ResponseEntity.ok(
                service.getTransactionHistory(accountId));
    }
}
