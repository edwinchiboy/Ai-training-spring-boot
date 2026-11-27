package com.zilla.wallet_ledger.core.wallet.models;

import com.zilla.wallet_ledger.core.commons.models.Audit;
import com.zilla.wallet_ledger.core.wallet.constants.WalletStatus;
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
 * Wallet aggregate holding customer balance.
 * Note: balance intentionally uses Double (PostgreSQL DOUBLE PRECISION) as the
 * baseline schema weakness to be diagnosed and safely migrated to NUMERIC(19, 4).
 */
@Getter
@Setter
@ToString(callSuper = true)
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
        name = "wallets",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_wallets_wallet_reference", columnNames = "wallet_reference")
        },
        indexes = {
                @Index(name = "idx_wallets_customer_id", columnList = "customer_id"),
                @Index(name = "idx_wallets_status", columnList = "status")
        }
)
public class Wallet extends Audit {

    @Column(name = "customer_id", nullable = false, updatable = false, length = 64)
    private String customerId;

    @Column(name = "wallet_reference", nullable = false, updatable = false, length = 64)
    private String walletReference;

    @Builder.Default
    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "NGN";

    @Builder.Default
    @Column(name = "balance", nullable = false)
    private Double balance = 0.0d;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private WalletStatus status = WalletStatus.ACTIVE;
}
