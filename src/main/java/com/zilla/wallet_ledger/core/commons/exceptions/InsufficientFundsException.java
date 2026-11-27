package com.zilla.wallet_ledger.core.commons.exceptions;

import org.springframework.http.HttpStatus;

public class InsufficientFundsException extends WalletLedgerException {

    public InsufficientFundsException(final String message) {
        super(message, HttpStatus.UNPROCESSABLE_ENTITY, "INSUFFICIENT_FUNDS");
    }
}
