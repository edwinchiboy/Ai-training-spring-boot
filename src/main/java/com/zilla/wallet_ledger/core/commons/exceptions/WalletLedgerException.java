package com.zilla.wallet_ledger.core.commons.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Base runtime exception carrying an HTTP status and optional machine-readable error code.
 */
@Getter
public class WalletLedgerException extends RuntimeException {

    private final HttpStatus httpStatus;
    private final String errorCode;

    public WalletLedgerException(final String message, final HttpStatus httpStatus) {
        this(message, httpStatus, null);
    }

    public WalletLedgerException(final String message, final HttpStatus httpStatus, final String errorCode) {
        super(message);
        this.httpStatus = httpStatus;
        this.errorCode = errorCode;
    }
}
