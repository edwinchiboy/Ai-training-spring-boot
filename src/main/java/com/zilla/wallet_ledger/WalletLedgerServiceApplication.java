package com.zilla.wallet_ledger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class WalletLedgerServiceApplication {

    public static void main(final String[] args) {
        SpringApplication.run(WalletLedgerServiceApplication.class, args);
    }
}
