package com.akanksh.banking_api.repository;

import com.akanksh.banking_api.model.Transaction;
import com.akanksh.banking_api.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    // All transactions for an account â€” newest first
    List<Transaction> findByAccountIdOrderByCreatedAtDesc(
            Long accountId);

    // Transactions filtered by type
    List<Transaction> findByAccountIdAndType(
            Long accountId,
            TransactionType type);

    // Total money deposited into account
    @Query("SELECT SUM(t.amount) FROM Transaction t " +
            "WHERE t.account.id = :accountId " +
            "AND t.type = 'DEPOSIT' " +
            "AND t.status = 'SUCCESS'")
    Double getTotalDeposits(@Param("accountId") Long accountId);

    // Total money withdrawn from account
    @Query("SELECT SUM(t.amount) FROM Transaction t " +
            "WHERE t.account.id = :accountId " +
            "AND t.type = 'WITHDRAW' " +
            "AND t.status = 'SUCCESS'")
    Double getTotalWithdrawals(@Param("accountId") Long accountId);
}
