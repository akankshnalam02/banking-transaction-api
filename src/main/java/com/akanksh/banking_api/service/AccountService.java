package com.akanksh.banking_api.service;

import com.akanksh.banking_api.model.*;
import com.akanksh.banking_api.repository.AccountRepository;
import com.akanksh.banking_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;

    public AccountService(AccountRepository accountRepo,
                          TransactionRepository txRepo) {
        this.accountRepo = accountRepo;
        this.txRepo      = txRepo;
    }

    public List<Account> getAllAccounts() {
        return accountRepo.findByActiveTrue();
    }

    public Account getById(Long id) {
        return accountRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found with id: " + id));
    }

    public Account createAccount(Account account) {
        if (account.getOwnerName() == null ||
                account.getOwnerName().trim().isEmpty())
            throw new RuntimeException("Owner name is required");

        if (account.getBalance() < 500)
            throw new RuntimeException(
                    "Minimum opening balance is â‚¹500");

        account.setActive(true);
        return accountRepo.save(account);
    }

    @Transactional
    public Account deposit(Long accountId, double amount) {
        if (amount <= 0)
            throw new RuntimeException(
                    "Deposit amount must be positive");

        if (amount > 100000)
            throw new RuntimeException(
                    "Single deposit cannot exceed â‚¹1,00,000");

        Account account = getById(accountId);

        if (!account.isActive())
            throw new RuntimeException("Account is not active");

        double newBalance = account.getBalance() + amount;
        account.setBalance(newBalance);
        accountRepo.save(account);

        txRepo.save(Transaction.builder()
                .account(account)
                .amount(amount)
                .type(TransactionType.DEPOSIT)
                .description("Deposit of â‚¹" + amount)
                .status(TransactionStatus.SUCCESS)
                .balanceAfter(newBalance)
                .build());

        return account;
    }

    @Transactional
    public Account withdraw(Long accountId, double amount) {
        if (amount <= 0)
            throw new RuntimeException(
                    "Withdrawal amount must be positive");

        Account account = getById(accountId);

        if (!account.isActive())
            throw new RuntimeException("Account is not active");

        if (account.getBalance() < amount)
            throw new RuntimeException(
                    "Insufficient balance. Available: â‚¹"
                            + account.getBalance());

        double balanceAfter = account.getBalance() - amount;
        if (balanceAfter < 500)
            throw new RuntimeException(
                    "Cannot withdraw. Minimum balance â‚¹500 must be maintained");

        account.setBalance(balanceAfter);
        accountRepo.save(account);

        txRepo.save(Transaction.builder()
                .account(account)
                .amount(amount)
                .type(TransactionType.WITHDRAW)
                .description("Withdrawal of â‚¹" + amount)
                .status(TransactionStatus.SUCCESS)
                .balanceAfter(balanceAfter)
                .build());

        return account;
    }

    @Transactional
    public String transfer(Long fromId, Long toId, double amount) {
        if (fromId.equals(toId))
            throw new RuntimeException(
                    "Cannot transfer to the same account");

        if (amount <= 0)
            throw new RuntimeException(
                    "Transfer amount must be positive");

        Account from = getById(fromId);
        Account to   = getById(toId);

        if (!from.isActive() || !to.isActive())
            throw new RuntimeException(
                    "One or both accounts are inactive");

        if (from.getBalance() < amount)
            throw new RuntimeException(
                    "Insufficient balance. Available: â‚¹"
                            + from.getBalance());

        if ((from.getBalance() - amount) < 500)
            throw new RuntimeException(
                    "Transfer would breach minimum balance of â‚¹500");

        from.setBalance(from.getBalance() - amount);
        accountRepo.save(from);

        to.setBalance(to.getBalance() + amount);
        accountRepo.save(to);

        txRepo.save(Transaction.builder()
                .account(from)
                .amount(amount)
                .type(TransactionType.TRANSFER_OUT)
                .description("Transfer to " + to.getAccountNumber())
                .status(TransactionStatus.SUCCESS)
                .balanceAfter(from.getBalance())
                .build());

        txRepo.save(Transaction.builder()
                .account(to)
                .amount(amount)
                .type(TransactionType.TRANSFER_IN)
                .description("Transfer from " + from.getAccountNumber())
                .status(TransactionStatus.SUCCESS)
                .balanceAfter(to.getBalance())
                .build());

        return "â‚¹" + amount + " transferred from "
                + from.getAccountNumber()
                + " to " + to.getAccountNumber();
    }

    public List<Transaction> getTransactionHistory(Long accountId) {
        getById(accountId);
        return txRepo.findByAccountIdOrderByCreatedAtDesc(accountId);
    }
}
