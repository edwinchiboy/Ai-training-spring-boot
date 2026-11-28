package com.zilla.wallet_ledger.core.wallet.dtos;

import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Data
public class WalletBalanceUpdateRequest {

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.0001", message = "Amount must be positive")
    private BigDecimal amount;

    @Size(max = 64, message = "Transaction reference must not exceed 64 characters")
    private String transactionReference;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
}
