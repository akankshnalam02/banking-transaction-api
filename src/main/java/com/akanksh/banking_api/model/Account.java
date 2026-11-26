package com.akanksh.banking_api.model;      // 1. where this file lives

import jakarta.persistence.*;               // 2. JPA annotations
import lombok.*;                            // 3. auto-generate boilerplate
import java.time.LocalDateTime;             // 4. date-time support

@Entity                                     // 5. this class = DB table
@Table(name = "accounts")                  // 6. table name in MySQL
@Data                                       // 7. auto getters + setters
@NoArgsConstructor                          // 8. empty constructor for JPA
@AllArgsConstructor                         // 9. full constructor
@Builder                                    // 10. clean object creation
public class Account {

    @Id                                     // 11. primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 12. auto-increment
    private Long id;

    @Column(unique = true, nullable = false) // 13. unique + required
    private String accountNumber;

    @Column(nullable = false)               // 14. required
    private String ownerName;

    @Column(nullable = false)               // 15. required
    private double balance;

    @Enumerated(EnumType.STRING)            // 16. save as "SAVINGS"/"CURRENT"
    private AccountType accountType;

    @Column(nullable = false)               // 17. required
    private boolean active = true;          // 18. default = active

    @Column(nullable = false)               // 19. required
    private LocalDateTime createdAt;        // 20. auto-set by @PrePersist

    @PrePersist                             // 21. runs before every save
    public void prePersist() {
        this.createdAt = LocalDateTime.now();           // set timestamp
        if (this.accountNumber == null) {
            this.accountNumber = "ACC-"
                    + System.currentTimeMillis();           // unique acc number
        }
    }
}
