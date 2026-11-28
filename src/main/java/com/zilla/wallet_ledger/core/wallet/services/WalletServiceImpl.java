package com.zilla.wallet_ledger.core.wallet.services;

import com.zilla.wallet_ledger.core.commons.exceptions.InsufficientFundsException;
import com.zilla.wallet_ledger.core.commons.exceptions.NotFoundException;
import com.zilla.wallet_ledger.core.commons.exceptions.WalletLedgerException;
import com.zilla.wallet_ledger.core.commons.services.BaseServiceImpl;
import com.zilla.wallet_ledger.core.customer.models.Customer;
import com.zilla.wallet_ledger.core.customer.services.interfaces.CustomerService;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionStatus;
import com.zilla.wallet_ledger.core.transaction.constants.TransactionType;
import com.zilla.wallet_ledger.core.transaction.dtos.TransactionDto;
import com.zilla.wallet_ledger.core.transaction.models.Transaction;
import com.zilla.wallet_ledger.core.transaction.services.interfaces.TransactionService;
import com.zilla.wallet_ledger.core.wallet.constants.WalletStatus;
import com.zilla.wallet_ledger.core.wallet.dtos.CreateWalletRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletBalanceUpdateRequest;
import com.zilla.wallet_ledger.core.wallet.dtos.WalletDto;
import com.zilla.wallet_ledger.core.wallet.models.Wallet;
import com.zilla.wallet_ledger.core.wallet.repositories.WalletRepository;
import com.zilla.wallet_ledger.core.wallet.services.interfaces.WalletService;
import com.zilla.wallet_ledger.core.wallethistory.constants.WalletActivityType;
import com.zilla.wallet_ledger.core.wallethistory.services.interfaces.WalletHistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class WalletServiceImpl extends BaseServiceImpl<Wallet, WalletRepository> implements WalletService {

    private final CustomerService customerService;
    private final TransactionService transactionService;
    private final WalletHistoryService walletHistoryService;

    public WalletServiceImpl(
            final WalletRepository repository,
            final CustomerService customerService,
            final TransactionService transactionService,
            final WalletHistoryService walletHistoryService) {
        super(repository);
        this.customerService = customerService;
        this.transactionService = transactionService;
        this.walletHistoryService = walletHistoryService;
    }

    @Override
    @Transactional
    public WalletDto createWallet(final CreateWalletRequest request) {
        final Customer customer = customerService.getById(request.getCustomerId());
        final String reference = (request.getWalletReference() == null || request.getWalletReference().trim().isEmpty())
                ? generateReference("WLT")
                : request.getWalletReference().trim();

        if (repository.existsByWalletReference(reference)) {
            throw new WalletLedgerException(
                    "Wallet reference already exists: " + reference,
                    HttpStatus.CONFLICT,
                    "DUPLICATE_WALLET_REFERENCE");
        }

        final String currency = (request.getCurrency() == null || request.getCurrency().trim().isEmpty())
                ? "NGN"
                : request.getCurrency().trim().toUpperCase();
        final BigDecimal openingBalance = request.getInitialBalance() == null
                ? BigDecimal.ZERO
                : request.getInitialBalance();

        final Wallet wallet = save(Wallet.builder()
                .customerId(customer.getId())
                .walletReference(reference)
                .currency(currency)
                .balance(BigDecimal.ZERO)
                .status(WalletStatus.ACTIVE)
                .build());

        if (openingBalance.compareTo(BigDecimal.ZERO) > 0) {
            processTransaction(
                    wallet.getId(),
                    TransactionType.CREDIT,
                    openingBalance,
                    generateReference("OPEN"),
                    "Opening wallet deposit");
            return WalletDto.from(getById(wallet.getId()));
        }

        return WalletDto.from(wallet);
    }

    @Override
    @Transactional(readOnly = true)
    public WalletDto getWalletById(final String id) {
        return WalletDto.from(getById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<WalletDto> getWalletsByCustomerId(final String customerId) {
        return repository.findAllByCustomerId(customerId)
                .stream()
                .map(WalletDto::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WalletDto> listWallets(final Pageable pageable) {
        return getAll(pageable).map(WalletDto::from);
    }

    @Override
    @Transactional
    public TransactionDto creditWallet(final String walletId, final WalletBalanceUpdateRequest request) {
        return processTransaction(
                walletId,
                TransactionType.CREDIT,
                request.getAmount(),
                request.getTransactionReference(),
                request.getDescription());
    }

    @Override
    @Transactional
    public TransactionDto debitWallet(final String walletId, final WalletBalanceUpdateRequest request) {
        return processTransaction(
                walletId,
                TransactionType.DEBIT,
                request.getAmount(),
                request.getTransactionReference(),
                request.getDescription());
    }

    @Override
    @Transactional
    public TransactionDto processTransaction(
            final String walletId,
            final TransactionType transactionType,
            final BigDecimal amount,
            final String transactionReference,
            final String description) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new WalletLedgerException(
                    "Transaction amount must be positive",
                    HttpStatus.BAD_REQUEST,
                    "INVALID_AMOUNT");
        }

        final Wallet wallet = getOneWithPessimisticWrite(walletId)
                .orElseThrow(() -> new NotFoundException("Wallet not found: " + walletId));

        if (wallet.getStatus() != WalletStatus.ACTIVE) {
            throw new WalletLedgerException(
                    "Wallet is not active: " + wallet.getStatus(),
                    HttpStatus.UNPROCESSABLE_ENTITY,
                    "WALLET_NOT_ACTIVE");
        }

        final String reference = (transactionReference == null || transactionReference.trim().isEmpty())
                ? generateReference("TXN")
                : transactionReference.trim();

        if (transactionService.existsByTransactionReference(reference)) {
            throw new WalletLedgerException(
                    "Duplicate transaction reference: " + reference,
                    HttpStatus.CONFLICT,
                    "DUPLICATE_TRANSACTION_REFERENCE");
        }

        final BigDecimal balanceBefore = wallet.getBalance();
        if (transactionType == TransactionType.DEBIT && balanceBefore.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient wallet balance");
        }

        final BigDecimal balanceAfter = transactionType == TransactionType.CREDIT
                ? balanceBefore.add(amount)
                : balanceBefore.subtract(amount);

        wallet.setBalance(balanceAfter);
        save(wallet);

        final Transaction transaction = transactionService.createRecord(
                wallet.getId(),
                wallet.getCurrency(),
                reference,
                transactionType,
                amount.doubleValue(),
                TransactionStatus.SUCCESSFUL,
                description);

        final WalletActivityType activityType = transactionType == TransactionType.CREDIT
                ? WalletActivityType.CREDIT
                : WalletActivityType.DEBIT;
        walletHistoryService.recordMovement(
                wallet.getId(),
                transaction.getId(),
                wallet.getCurrency(),
                activityType,
                amount,
                balanceBefore,
                balanceAfter,
                description);

        return TransactionDto.from(transaction);
    }

    private String generateReference(final String prefix) {
        return prefix + "-" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
}
