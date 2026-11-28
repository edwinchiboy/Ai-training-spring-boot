package com.zilla.wallet_ledger.core.wallet.dtos;

import lombok.Data;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Data
public class CreateWalletRequest {

    @NotBlank(message = "Customer ID is required")
    private String customerId;

    @Size(max = 64, message = "Wallet reference must not exceed 64 characters")
    private String walletReference;

    @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter uppercase ISO code")
    private String currency = "NGN";

    @DecimalMin(value = "0.0", message = "Initial balance cannot be negative")
    private BigDecimal initialBalance = BigDecimal.ZERO;
}
