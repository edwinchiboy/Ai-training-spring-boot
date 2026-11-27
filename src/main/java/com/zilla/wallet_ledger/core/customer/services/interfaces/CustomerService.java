package com.zilla.wallet_ledger.core.customer.services.interfaces;

import com.zilla.wallet_ledger.core.commons.services.interfaces.BaseService;
import com.zilla.wallet_ledger.core.customer.dtos.CreateCustomerRequest;
import com.zilla.wallet_ledger.core.customer.dtos.CustomerDto;
import com.zilla.wallet_ledger.core.customer.models.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService extends BaseService<Customer> {

    CustomerDto createCustomer(CreateCustomerRequest request);

    CustomerDto getCustomerById(String id);

    Page<CustomerDto> listCustomers(Pageable pageable);
}
