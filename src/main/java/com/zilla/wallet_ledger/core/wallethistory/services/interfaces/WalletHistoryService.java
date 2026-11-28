package com.zilla.wallet_ledger.core.wallethistory.services.interfaces;

import com.zilla.wallet_ledger.core.commons.services.interfaces.BaseService;
import com.zilla.wallet_ledger.core.wallethistory.constants.WalletActivityType;
import com.zilla.wallet_ledger.core.wallethistory.dtos.WalletHistoryDto;
import com.zilla.wallet_ledger.core.wallethistory.models.WalletHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface WalletHistoryService extends BaseService<WalletHistory> {

    WalletHistory recordMovement(
            String walletId,
            String transactionId,
            String currency,
            WalletActivityType activityType,
            BigDecimal amount,
            BigDecimal balanceBefore,
            BigDecimal balanceAfter,
            String narration);

    WalletHistoryDto getWalletHistoryById(String id);

    Page<WalletHistoryDto> listWalletHistories(Pageable pageable);

    Page<WalletHistoryDto> getWalletHistoriesByWalletId(String walletId, Pageable pageable);

    List<WalletHistoryDto> getWalletHistoriesByTransactionId(String transactionId);
}
