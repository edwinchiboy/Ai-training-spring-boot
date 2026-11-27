package com.zilla.wallet_ledger.core.transaction.dtos;

import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.models.Transaction;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class TransactionDto {

    private String id;
    private String transactionReference;
    private String walletId;
    private TransactionType transactionType;
    private Double amount;
    private String currency;
    private TransactionStatus status;
    private String description;
    private Instant createdAt;

    public static TransactionDto from(final Transaction transaction) {
        return TransactionDto.builder()
                .id(transaction.getId())
                .transactionReference(transaction.getTransactionReference())
                .walletId(transaction.getWalletId())
                .transactionType(transaction.getTransactionType())
                .amount(transaction.getAmount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus())
                .description(transaction.getDescription())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
