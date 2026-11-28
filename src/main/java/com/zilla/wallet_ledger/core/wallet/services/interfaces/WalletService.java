package com.zilla.wallet_ledger.core.wallet.services.interfaces;

import com.zilla.wallet_ledger.core.commons.services.interfaces.BaseService;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.wallet.dtos.CreateWalletRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletBalanceUpdateRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletDto;
import com.zilla.wallet_ledger.core.wallet.models.Wallet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface WalletService extends BaseService<Wallet> {

    WalletDto createWallet(CreateWalletRequest request);

    WalletDto getWalletById(String id);

    List<WalletDto> getWalletsByCustomerId(String customerId);

    Page<WalletDto> listWallets(Pageable pageable);

    TransactionDto creditWallet(String walletId, WalletBalanceUpdateRequest request);

    TransactionDto debitWallet(String walletId, WalletBalanceUpdateRequest request);

    TransactionDto processTransaction(
            String walletId,
            TransactionType transactionType,
            BigDecimal amount,
            String transactionReference,
            String description);
}
