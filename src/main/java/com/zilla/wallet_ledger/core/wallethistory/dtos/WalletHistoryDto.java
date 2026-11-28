package com.zilla.wallet_ledger.core.wallethistory.dtos;

import com.zilla.wallet_ledger.core.wallethistory.constants.WalletActivityType;
import com.zilla.wallet_ledger.core.wallethistory.models.WalletHistory;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
public class WalletHistoryDto {

    private String id;
    private String walletId;
    private String transactionId;
    private WalletActivityType activityType;
    private BigDecimal amount;
    private BigDecimal balanceBefore;
    private BigDecimal balanceAfter;
    private String currency;
    private String narration;
    private Instant createdAt;

    public static WalletHistoryDto from(final WalletHistory history) {
        return WalletHistoryDto.builder()
                .id(history.getId())
                .walletId(history.getWalletId())
                .transactionId(history.getTransactionId())
                .activityType(history.getActivityType())
                .amount(history.getAmount())
                .balanceBefore(history.getBalanceBefore())
                .balanceAfter(history.getBalanceAfter())
                .currency(history.getCurrency())
                .narration(history.getNarration())
                .createdAt(history.getCreatedAt())
                .build();
    }
}
