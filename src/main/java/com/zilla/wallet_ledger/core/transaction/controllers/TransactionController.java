package com.zilla.wallet_ledger.core.transaction.controllers;

import com.zilla.wallet_ledger.core.commons.dtos.ApiResponse;
import com.zilla.wallet_ledger.core.transaction.dtos.CreateTransactionRequest;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.transaction.services.interfaces.TransactionService;
import com.zilla.wallet_ledger.core.wallet.services.interfaces.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final WalletService walletService;

    @PostMapping
    public ResponseEntity<ApiResponse<TransactionDto>> createTransaction(
            @Valid @RequestBody final CreateTransactionRequest request) {
        final TransactionDto result = walletService.processTransaction(
                request.getWalletId(),
                request.getTransactionType(),
                request.getAmount() == null ? null : BigDecimal.valueOf(request.getAmount()),
                request.getTransactionReference(),
                request.getDescription());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Transaction processed successfully", result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<TransactionDto>>> listTransactions(final Pageable pageable) {
        return ResponseEntity.ok(
                ApiResponse.ok("Transactions retrieved", transactionService.listTransactions(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TransactionDto>> getTransaction(@PathVariable final String id) {
        return ResponseEntity.ok(
                ApiResponse.ok("Transaction retrieved", transactionService.getTransactionById(id)));
    }

    @GetMapping("/reference/{reference}")
    public ResponseEntity<ApiResponse<TransactionDto>> getTransactionByReference(
            @PathVariable final String reference) {
        return ResponseEntity.ok(
                ApiResponse.ok("Transaction retrieved", transactionService.getTransactionByReference(reference)));
    }

    @GetMapping("/wallet/{walletId}")
    public ResponseEntity<ApiResponse<Page<TransactionDto>>> getTransactionsByWallet(
            @PathVariable final String walletId,
            final Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Wallet transactions retrieved",
                transactionService.getTransactionsByWalletId(walletId, pageable)));
    }
}
