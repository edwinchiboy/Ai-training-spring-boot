package com.zilla.wallet_ledger.core.wallethistory.controllers;

import com.zilla.wallet_ledger.core.commons.dtos.ApiResponse;
import com.zilla.wallet_ledger.core.wallethistory.dtos.WalletHistoryDto;
import com.zilla.wallet_ledger.core.wallethistory.services.interfaces.WalletHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wallet-histories")
@RequiredArgsConstructor
public class WalletHistoryController {

    private final WalletHistoryService walletHistoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<WalletHistoryDto>>> listWalletHistories(final Pageable pageable) {
        return ResponseEntity.ok(
                ApiResponse.ok("Wallet histories retrieved", walletHistoryService.listWalletHistories(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WalletHistoryDto>> getWalletHistory(@PathVariable final String id) {
        return ResponseEntity.ok(
                ApiResponse.ok("Wallet history retrieved", walletHistoryService.getWalletHistoryById(id)));
    }

    @GetMapping("/wallet/{walletId}")
    public ResponseEntity<ApiResponse<Page<WalletHistoryDto>>> getByWallet(
            @PathVariable final String walletId,
            final Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Wallet histories retrieved",
                walletHistoryService.getWalletHistoriesByWalletId(walletId, pageable)));
    }

    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<ApiResponse<List<WalletHistoryDto>>> getByTransaction(
            @PathVariable final String transactionId) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Wallet histories retrieved",
                walletHistoryService.getWalletHistoriesByTransactionId(transactionId)));
    }
}
