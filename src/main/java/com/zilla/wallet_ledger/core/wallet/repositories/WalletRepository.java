package com.zilla.wallet_ledger.core.wallet.repositories;

import com.zilla.wallet_ledger.core.commons.repositories.BaseRepository;
import com.zilla.wallet_ledger.core.wallet.models.Wallet;

import java.util.List;
import java.util.Optional;

public interface WalletRepository extends BaseRepository<Wallet> {

    List<Wallet> findAllByCustomerId(String customerId);

    Optional<Wallet> findByWalletReference(String walletReference);

    boolean existsByWalletReference(String walletReference);
}
