package com.zilla.wallet_ledger.core.transaction.services;

import com.zilla.wallet_ledger.core.commons.exceptions.NotFoundException;
import com.zilla.wallet_ledger.core.commons.services.BaseServiceImpl;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.transaction.models.Transaction;
import com.zilla.wallet_ledger.core.transaction.repositories.TransactionRepository;
import com.zilla.wallet_ledger.core.transaction.services.interfaces.TransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionServiceImpl
        extends BaseServiceImpl<Transaction, TransactionRepository>
        implements TransactionService {

    public TransactionServiceImpl(final TransactionRepository repository) {
        super(repository);
    }

    @Override
    @Transactional
    public Transaction createRecord(
            final String walletId,
            final String currency,
            final String transactionReference,
            final TransactionType transactionType,
            final Double amount,
            final TransactionStatus status,
            final String description) {
        final Transaction transaction = Transaction.builder()
                .transactionReference(transactionReference)
                .walletId(walletId)
                .transactionType(transactionType)
                .amount(amount)
                .currency(currency)
                .status(status)
                .description(description)
                .build();
        return save(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByTransactionReference(final String transactionReference) {
        return repository.existsByTransactionReference(transactionReference);
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getTransactionById(final String id) {
        return TransactionDto.from(getById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionDto getTransactionByReference(final String reference) {
        return repository.findByTransactionReference(reference)
                .map(TransactionDto::from)
                .orElseThrow(() -> new NotFoundException("Transaction not found for reference: " + reference));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransactionDto> listTransactions(final Pageable pageable) {
        return getAll(pageable).map(TransactionDto::from);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TransactionDto> getTransactionsByWalletId(final String walletId, final Pageable pageable) {
        return repository.findAllByWalletIdOrderByCreatedAtDesc(walletId, pageable)
                .map(TransactionDto::from);
    }
}
