package com.zilla.wallet_ledger.core.wallet.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.wallet.constants.WalletStatus;
import com.zilla.wallet_ledger.core.wallet.dtos.CreateWalletRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletBalanceUpdateRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletDto;
import com.zilla.wallet_ledger.core.wallet.services.interfaces.WalletService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(WalletController.class)
class WalletControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private WalletService walletService;

    @Test
    void createWallet_returnsCreatedWallet() throws Exception {
        final CreateWalletRequest request = new CreateWalletRequest();
        request.setCustomerId("cust-1");
        request.setCurrency("NGN");
        request.setInitialBalance(new BigDecimal("500.00"));

        when(walletService.createWallet(any(CreateWalletRequest.class)))
                .thenReturn(WalletDto.builder()
                        .id("wlt-1")
                        .customerId("cust-1")
                        .walletReference("WLT-001")
                        .currency("NGN")
                        .balance(new BigDecimal("500.00"))
                        .status(WalletStatus.ACTIVE)
                        .build());

        mockMvc.perform(post("/api/v1/wallets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Wallet created successfully"))
                .andExpect(jsonPath("$.data.id").value("wlt-1"))
                .andExpect(jsonPath("$.data.balance").value(500.0));
    }

    @Test
    void creditWallet_returnsTransactionDto() throws Exception {
        final WalletBalanceUpdateRequest request = new WalletBalanceUpdateRequest();
        request.setAmount(new BigDecimal("100.25"));
        request.setDescription("Deposit");

        when(walletService.creditWallet(eq("wlt-1"), any(WalletBalanceUpdateRequest.class)))
                .thenReturn(TransactionDto.builder()
                        .id("txn-1")
                        .transactionReference("TXN-1")
                        .walletId("wlt-1")
                        .transactionType(TransactionType.CREDIT)
                        .amount(100.25d)
                        .currency("NGN")
                        .status(TransactionStatus.SUCCESSFUL)
                        .build());

        mockMvc.perform(post("/api/v1/wallets/wlt-1/credit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.transactionType").value("CREDIT"))
                .andExpect(jsonPath("$.data.amount").value(100.25d));
    }
}
