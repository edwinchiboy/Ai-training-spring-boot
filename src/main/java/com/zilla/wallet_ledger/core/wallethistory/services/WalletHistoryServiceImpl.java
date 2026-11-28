package com.zilla.wallet_ledger.core.wallethistory.services;

import com.zilla.wallet_ledger.core.commons.services.BaseServiceImpl;
import com.zilla.wallet_ledger.core.wallethistory.constants.WalletActivityType;
import com.zilla.wallet_ledger.core.wallethistory.dtos.WalletHistoryDto;
import com.zilla.wallet_ledger.core.wallethistory.models.WalletHistory;
import com.zilla.wallet_ledger.core.wallethistory.repositories.WalletHistoryRepository;
import com.zilla.wallet_ledger.core.wallethistory.services.interfaces.WalletHistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WalletHistoryServiceImpl
        extends BaseServiceImpl<WalletHistory, WalletHistoryRepository>
        implements WalletHistoryService {

    public WalletHistoryServiceImpl(final WalletHistoryRepository repository) {
        super(repository);
    }

    @Override
    @Transactional
    public WalletHistory recordMovement(
            final String walletId,
            final String transactionId,
            final String currency,
            final WalletActivityType activityType,
            final BigDecimal amount,
            final BigDecimal balanceBefore,
            final BigDecimal balanceAfter,
            final String narration) {
        final WalletHistory entry = WalletHistory.builder()
                .walletId(walletId)
                .transactionId(transactionId)
                .activityType(activityType)
                .amount(amount)
                .balanceBefore(balanceBefore)
                .balanceAfter(balanceAfter)
                .currency(currency)
                .narration(narration)
                .build();
        return save(entry);
    }

    @Override
    @Transactional(readOnly = true)
    public WalletHistoryDto getWalletHistoryById(final String id) {
        return WalletHistoryDto.from(getById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WalletHistoryDto> listWalletHistories(final Pageable pageable) {
        return getAll(pageable).map(WalletHistoryDto::from);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WalletHistoryDto> getWalletHistoriesByWalletId(final String walletId, final Pageable pageable) {
        return repository.findAllByWalletIdOrderByCreatedAtDesc(walletId, pageable)
                .map(WalletHistoryDto::from);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WalletHistoryDto> getWalletHistoriesByTransactionId(final String transactionId) {
        return repository.findAllByTransactionId(transactionId)
                .stream()
                .map(WalletHistoryDto::from)
                .collect(Collectors.toList());
    }
}
