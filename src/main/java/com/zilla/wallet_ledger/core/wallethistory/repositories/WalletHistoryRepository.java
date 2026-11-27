package com.zilla.wallet_ledger.core.wallethistory.repositories;

import com.zilla.wallet_ledger.core.commons.repositories.BaseRepository;
import com.zilla.wallet_ledger.core.wallethistory.models.WalletHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WalletHistoryRepository extends BaseRepository<WalletHistory> {

    Page<WalletHistory> findAllByWalletIdOrderByCreatedAtDesc(String walletId, Pageable pageable);

    List<WalletHistory> findAllByTransactionId(String transactionId);
}
