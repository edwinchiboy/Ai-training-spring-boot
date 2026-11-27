package com.zilla.wallet_ledger.core.transaction.repositories;

import com.zilla.wallet_ledger.core.commons.repositories.BaseRepository;
import com.zilla.wallet_ledger.core.transaction.models.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TransactionRepository extends BaseRepository<Transaction> {

    Page<Transaction> findAllByWalletIdOrderByCreatedAtDesc(String walletId, Pageable pageable);

    Optional<Transaction> findByTransactionReference(String transactionReference);

    boolean existsByTransactionReference(String transactionReference);
}
