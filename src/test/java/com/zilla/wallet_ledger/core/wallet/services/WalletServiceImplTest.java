package com.zilla.wallet_ledger.core.wallet.services;

import com.zilla.wallet_ledger.core.commons.exceptions.InsufficientFundsException;
import com.zilla.wallet_ledger.core.commons.exceptions.WalletLedgerException;
import com.zilla.wallet_ledger.core.customer.services.interfaces.CustomerService;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.transaction.models.Transaction;
import com.zilla.wallet_ledger.core.transaction.services.interfaces.TransactionService;
import com.zilla.wallet_ledger.core.wallet.constants.WalletStatus;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletBalanceUpdateRequest;
import com.zilla.wallet_ledger.core.wallet.models.Wallet;
import com.zilla.wallet_ledger.core.wallet.repositories.WalletRepository;
import com.zilla.wallet_ledger.core.wallethistory.constants.WalletActivityType;
import com.zilla.wallet_ledger.core.wallethistory.models.WalletHistory;
import com.zilla.wallet_ledger.core.wallethistory.services.interfaces.WalletHistoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WalletServiceImplTest {

    @Mock
    private WalletRepository walletRepository;
    @Mock
    private CustomerService customerService;
    @Mock
    private TransactionService transactionService;
    @Mock
    private WalletHistoryService walletHistoryService;

    @InjectMocks
    private WalletServiceImpl walletService;

    private Wallet activeWallet;

    @BeforeEach
    void setUp() {
        activeWallet = Wallet.builder()
                .customerId("cust-1")
                .walletReference("WLT-001")
                .currency("NGN")
                .balance(new BigDecimal("1000.00"))
                .status(WalletStatus.ACTIVE)
                .build();
        activeWallet.setId("wlt-1");
    }

    @Test
    void creditWallet_updatesBalanceAndRecordsHistories() {
        final WalletBalanceUpdateRequest request = new WalletBalanceUpdateRequest();
        request.setAmount(new BigDecimal("250.50"));
        request.setTransactionReference("TXN-CREDIT-1");
        request.setDescription("Top up");

        when(walletRepository.findOneById_("wlt-1")).thenReturn(Optional.of(activeWallet));
        when(transactionService.existsByTransactionReference("TXN-CREDIT-1")).thenReturn(false);
        when(walletRepository.save(any(Wallet.class))).thenAnswer(inv -> inv.getArgument(0));

        final Transaction savedTx = Transaction.builder()
                .transactionReference("TXN-CREDIT-1")
                .walletId("wlt-1")
                .transactionType(TransactionType.CREDIT)
                .amount(250.50d)
                .currency("NGN")
                .status(TransactionStatus.SUCCESSFUL)
                .description("Top up")
                .build();
        savedTx.setId("txn-1");

        when(transactionService.createRecord(
                eq("wlt-1"), eq("NGN"), eq("TXN-CREDIT-1"), eq(TransactionType.CREDIT),
                eq(250.50d), eq(TransactionStatus.SUCCESSFUL), eq("Top up")))
                .thenReturn(savedTx);
        when(walletHistoryService.recordMovement(
                eq("wlt-1"), eq("txn-1"), eq("NGN"), eq(WalletActivityType.CREDIT),
                eq(new BigDecimal("250.50")), eq(new BigDecimal("1000.00")), eq(new BigDecimal("1250.50")), eq("Top up")))
                .thenReturn(WalletHistory.builder().build());

        final TransactionDto result = walletService.creditWallet("wlt-1", request);

        assertThat(result.getId()).isEqualTo("txn-1");
        assertThat(result.getWalletId()).isEqualTo("wlt-1");
        assertThat(activeWallet.getBalance()).isEqualByComparingTo("1250.50");
        verify(walletHistoryService).recordMovement(
                "wlt-1",
                "txn-1",
                "NGN",
                WalletActivityType.CREDIT,
                new BigDecimal("250.50"),
                new BigDecimal("1000.00"),
                new BigDecimal("1250.50"),
                "Top up");
    }

    @Test
    void debitWallet_throwsInsufficientFundsWhenBalanceTooLow() {
        final WalletBalanceUpdateRequest request = new WalletBalanceUpdateRequest();
        request.setAmount(new BigDecimal("1500.00"));
        request.setTransactionReference("TXN-DEBIT-FAIL");

        when(walletRepository.findOneById_("wlt-1")).thenReturn(Optional.of(activeWallet));
        when(transactionService.existsByTransactionReference("TXN-DEBIT-FAIL")).thenReturn(false);

        assertThatThrownBy(() -> walletService.debitWallet("wlt-1", request))
                .isInstanceOf(InsufficientFundsException.class)
                .hasMessageContaining("Insufficient wallet balance");
    }

    @Test
    void creditWallet_throwsWhenWalletFrozen() {
        activeWallet.setStatus(WalletStatus.FROZEN);
        final WalletBalanceUpdateRequest request = new WalletBalanceUpdateRequest();
        request.setAmount(new BigDecimal("100.00"));

        when(walletRepository.findOneById_("wlt-1")).thenReturn(Optional.of(activeWallet));

        assertThatThrownBy(() -> walletService.creditWallet("wlt-1", request))
                .isInstanceOf(WalletLedgerException.class)
                .hasMessageContaining("FROZEN");
    }
}
