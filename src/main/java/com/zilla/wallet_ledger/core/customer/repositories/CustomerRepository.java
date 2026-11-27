package com.zilla.wallet_ledger.core.customer.repositories;

import com.zilla.wallet_ledger.core.commons.repositories.BaseRepository;
import com.zilla.wallet_ledger.core.customer.models.Customer;

import java.util.Optional;

public interface CustomerRepository extends BaseRepository<Customer> {

    boolean existsByEmailIgnoreCase(String email);

    Optional<Customer> findByEmailIgnoreCase(String email);
}
