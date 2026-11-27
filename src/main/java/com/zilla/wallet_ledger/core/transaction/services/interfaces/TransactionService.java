package com.zilla.wallet_ledger.core.transaction.services.interfaces;

import com.zilla.wallet_ledger.core.commons.services.interfaces.BaseService;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.transaction.models.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransactionService extends BaseService<Transaction> {

    Transaction createRecord(
            String walletId,
            String currency,
            String transactionReference,
            TransactionType transactionType,
            Double amount,
            TransactionStatus status,
            String description);

    boolean existsByTransactionReference(String transactionReference);

    TransactionDto getTransactionById(String id);

    TransactionDto getTransactionByReference(String reference);

    Page<TransactionDto> listTransactions(Pageable pageable);

    Page<TransactionDto> getTransactionsByWalletId(String walletId, Pageable pageable);
}
