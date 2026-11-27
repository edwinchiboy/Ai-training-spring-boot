package com.zilla.wallet_ledger.core.wallethistory.models;

import com.zilla.wallet_ledger.core.commons.models.Audit;
import com.zilla.wallet_ledger.core.wallethistory.constants.WalletActivityType;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * Immutable wallet balance movement log entry linked to a transaction.
 * Note: amount, balanceBefore, and balanceAfter intentionally use Double
 * (PostgreSQL DOUBLE PRECISION) in the baseline schema.
 */
@Getter
@Setter
@ToString(callSuper = true)
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
        name = "wallet_history",
        indexes = {
                @Index(name = "idx_wallet_history_wallet_id", columnList = "wallet_id"),
                @Index(name = "idx_wallet_history_transaction_id", columnList = "transaction_id"),
                @Index(name = "idx_wallet_history_wallet_created_at", columnList = "wallet_id, created_at")
        }
)
public class WalletHistory extends Audit {

    @Column(name = "wallet_id", nullable = false, updatable = false, length = 64)
    private String walletId;

    @Column(name = "transaction_id", nullable = false, updatable = false, length = 64)
    private String transactionId;

    @Enumerated(EnumType.STRING)
    @Column(name = "activity_type", nullable = false, updatable = false, length = 20)
    private WalletActivityType activityType;

    @Column(name = "amount", nullable = false, updatable = false)
    private Double amount;

    @Column(name = "balance_before", nullable = false, updatable = false)
    private Double balanceBefore;

    @Column(name = "balance_after", nullable = false, updatable = false)
    private Double balanceAfter;

    @Column(name = "currency", nullable = false, updatable = false, length = 3)
    private String currency;

    @Column(name = "narration", length = 255)
    private String narration;
}
