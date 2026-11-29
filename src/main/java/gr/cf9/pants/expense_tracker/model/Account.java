package gr.cf9.pants.expense_tracker.model;

import gr.cf9.pants.expense_tracker.core.enums.AccountType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Represents a financial account (bucket) owned by a specific user.
 * <p>
 * This entity maps to the "accounts" table and stores the initialBalance
 * for different tracking categories (e.g., Cash, Savings, Vacation Fund).
 * </p>
 *
 * @author PanTs
 */

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "accounts",
        uniqueConstraints = {
            @UniqueConstraint(
                name = "uk_accounts_name_user",
                columnNames = {"name", "user_id"}
            )
        }
)
public class Account extends AbstractEntity{

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal initialBalance = BigDecimal.ZERO;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal balance = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 50)
    private AccountType accountType;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
