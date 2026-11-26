package com.akanksh.banking_api.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Links this transaction to an Account
    // Many transactions â†’ belong to â†’ One account
    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    private double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private String description;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private double balanceAfter;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
