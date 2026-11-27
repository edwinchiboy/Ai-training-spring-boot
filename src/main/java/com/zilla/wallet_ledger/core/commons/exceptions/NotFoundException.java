package com.zilla.wallet_ledger.core.commons.exceptions;

import org.springframework.http.HttpStatus;

public class NotFoundException extends WalletLedgerException {

    public NotFoundException(final String message) {
        super(message, HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND");
    }
}
