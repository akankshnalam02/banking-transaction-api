package com.akanksh.banking_api.repository;

import com.akanksh.banking_api.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface AccountRepository
        extends JpaRepository<Account, Long> {

    // Spring generates SQL from method name
    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByOwnerName(String ownerName);

    List<Account> findByActiveTrue();

    List<Account> findByBalanceGreaterThanEqual(double amount);

    boolean existsByAccountNumber(String accountNumber);

    // Custom JPQL query
    @Query("SELECT a FROM Account a " +
            "WHERE a.balance BETWEEN :min AND :max")
    List<Account> findByBalanceBetween(double min, double max);
}
