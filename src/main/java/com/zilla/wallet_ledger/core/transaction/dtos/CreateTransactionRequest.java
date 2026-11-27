package com.zilla.wallet_ledger.core.transaction.dtos;

import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
public class CreateTransactionRequest {

    @NotBlank(message = "Wallet ID is required")
    private String walletId;

    @NotNull(message = "Transaction type is required")
    private TransactionType transactionType;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0001", message = "Amount must be positive")
    private Double amount;

    @Size(max = 64, message = "Transaction reference must not exceed 64 characters")
    private String transactionReference;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
}
