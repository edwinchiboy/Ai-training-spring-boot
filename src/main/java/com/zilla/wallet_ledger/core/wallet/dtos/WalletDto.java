package com.zilla.wallet_ledger.core.wallet.dtos;

import com.zilla.wallet_ledger.core.wallet.constants.WalletStatus;
import com.zilla.wallet_ledger.core.wallet.models.Wallet;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
public class WalletDto {

    private String id;
    private String customerId;
    private String walletReference;
    private String currency;
    private BigDecimal balance;
    private WalletStatus status;
    private Instant createdAt;

    public static WalletDto from(final Wallet wallet) {
        return WalletDto.builder()
                .id(wallet.getId())
                .customerId(wallet.getCustomerId())
                .walletReference(wallet.getWalletReference())
                .currency(wallet.getCurrency())
                .balance(wallet.getBalance())
                .status(wallet.getStatus())
                .createdAt(wallet.getCreatedAt())
                .build();
    }
}
