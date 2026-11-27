package com.zilla.wallet_ledger.core.wallet.controllers;

import com.zilla.wallet_ledger.core.commons.dtos.ApiResponse;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.wallet.dtos.CreateWalletRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletBalanceUpdateRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletDto;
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
import java.util.List;

@RestController
@RequestMapping("/api/v1/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping
    public ResponseEntity<ApiResponse<WalletDto>> createWallet(
            @Valid @RequestBody final CreateWalletRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Wallet created successfully", walletService.createWallet(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<WalletDto>>> listWallets(final Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok("Wallets retrieved", walletService.listWallets(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WalletDto>> getWallet(@PathVariable final String id) {
        return ResponseEntity.ok(ApiResponse.ok("Wallet retrieved", walletService.getWalletById(id)));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<WalletDto>>> getWalletsByCustomer(
            @PathVariable final String customerId) {
        return ResponseEntity.ok(
                ApiResponse.ok("Customer wallets retrieved", walletService.getWalletsByCustomerId(customerId)));
    }

    @PostMapping("/{id}/credit")
    public ResponseEntity<ApiResponse<TransactionDto>> creditWallet(
            @PathVariable final String id,
            @Valid @RequestBody final WalletBalanceUpdateRequest request) {
        return ResponseEntity.ok(
                ApiResponse.ok("Wallet credited successfully", walletService.creditWallet(id, request)));
    }

    @PostMapping("/{id}/debit")
    public ResponseEntity<ApiResponse<TransactionDto>> debitWallet(
            @PathVariable final String id,
            @Valid @RequestBody final WalletBalanceUpdateRequest request) {
        return ResponseEntity.ok(
                ApiResponse.ok("Wallet debited successfully", walletService.debitWallet(id, request)));
    }
}
