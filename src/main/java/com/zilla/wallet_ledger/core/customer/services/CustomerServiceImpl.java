package com.zilla.wallet_ledger.core.customer.services;

import com.zilla.wallet_ledger.core.commons.exceptions.WalletLedgerException;
import com.zilla.wallet_ledger.core.commons.services.BaseServiceImpl;
import com.zilla.wallet_ledger.core.customer.constants.CustomerStatus;
import com.zilla.wallet_ledger.core.customer.dtos.CreateCustomerRequest;
import com.zilla.wallet_ledger.core.customer.dtos.CustomerDto;
import com.zilla.wallet_ledger.core.customer.models.Customer;
import com.zilla.wallet_ledger.core.customer.repositories.CustomerRepository;
import com.zilla.wallet_ledger.core.customer.services.interfaces.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerServiceImpl extends BaseServiceImpl<Customer, CustomerRepository> implements CustomerService {

    public CustomerServiceImpl(final CustomerRepository repository) {
        super(repository);
    }

    @Override
    @Transactional
    public CustomerDto createCustomer(final CreateCustomerRequest request) {
        final String normalizedEmail = request.getEmail().trim().toLowerCase();
        if (repository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new WalletLedgerException(
                    "Customer with email already exists: " + normalizedEmail,
                    HttpStatus.CONFLICT,
                    "DUPLICATE_CUSTOMER_EMAIL");
        }
        final Customer customer = Customer.builder()
                .firstName(request.getFirstName().trim())
                .lastName(request.getLastName().trim())
                .email(normalizedEmail)
                .phoneNumber(request.getPhoneNumber().trim())
                .status(CustomerStatus.ACTIVE)
                .build();
        return CustomerDto.from(save(customer));
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerDto getCustomerById(final String id) {
        return CustomerDto.from(getById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerDto> listCustomers(final Pageable pageable) {
        return getAll(pageable).map(CustomerDto::from);
    }
}
