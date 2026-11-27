package com.zilla.wallet_ledger.core.customer.controllers;

import com.zilla.wallet_ledger.core.commons.dtos.ApiResponse;
import com.zilla.wallet_ledger.core.customer.dtos.CreateCustomerRequest;
import com.zilla.wallet_ledger.core.customer.dtos.CustomerDto;
import com.zilla.wallet_ledger.core.customer.services.interfaces.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerDto>> createCustomer(
            @Valid @RequestBody final CreateCustomerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Customer created successfully", customerService.createCustomer(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CustomerDto>>> listCustomers(final Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok("Customers retrieved", customerService.listCustomers(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> getCustomer(@PathVariable final String id) {
        return ResponseEntity.ok(ApiResponse.ok("Customer retrieved", customerService.getCustomerById(id)));
    }
}
