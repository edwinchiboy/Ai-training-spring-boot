package com.zilla.wallet_ledger.core.transaction.models;

import com.zilla.wallet_ledger.core.commons.models.Audit;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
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
import javax.persistence.UniqueConstraint;

/**
 * Payment transaction record associated with a wallet.
 * Note: amount intentionally uses Double (PostgreSQL DOUBLE PRECISION) in the baseline schema.
 */
@Getter
@Setter
@ToString(callSuper = true)
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
        name = "transactions",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_transactions_reference", columnNames = "transaction_reference")
        },
        indexes = {
                @Index(name = "idx_transactions_wallet_id", columnList = "wallet_id"),
                @Index(name = "idx_transactions_status", columnList = "status"),
                @Index(name = "idx_transactions_created_at", columnList = "created_at")
        }
)
public class Transaction extends Audit {

    @Column(name = "transaction_reference", nullable = false, updatable = false, length = 64)
    private String transactionReference;

    @Column(name = "wallet_id", nullable = false, updatable = false, length = 64)
    private String walletId;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type", nullable = false, updatable = false, length = 20)
    private TransactionType transactionType;

    @Column(name = "amount", nullable = false, updatable = false)
    private Double amount;

    @Column(name = "currency", nullable = false, updatable = false, length = 3)
    private String currency;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TransactionStatus status = TransactionStatus.PENDING;

    @Column(name = "description", length = 500)
    private String description;
}
