package com.zilla.wallet_ledger.core.customer.dtos;

import com.zilla.wallet_ledger.core.customer.constants.CustomerStatus;
import com.zilla.wallet_ledger.core.customer.models.Customer;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class CustomerDto {

    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private CustomerStatus status;
    private Instant createdAt;

    public static CustomerDto from(final Customer customer) {
        return CustomerDto.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .status(customer.getStatus())
                .createdAt(customer.getCreatedAt())
                .build();
    }
}
