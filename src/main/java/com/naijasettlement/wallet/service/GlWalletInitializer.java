package com.naijasettlement.wallet.service;

import com.naijasettlement.wallet.entity.Wallet;
import com.naijasettlement.wallet.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class GlWalletInitializer implements CommandLineRunner {

    private final WalletRepository walletRepository;

    @Override
    @Transactional
    public void run(String... args) {
        log.info("Checking the existence of the master general ledger");

        boolean exists = walletRepository.findByWalletId("9999999999").isPresent();

        if (exists) {
            log.info("Master general ledger exists :)");
            return;
        }

        Wallet glWallet = new Wallet();

        glWallet.setBalance(100_000_000L);
        glWallet.setWalletId("9999999999");

        walletRepository.save(glWallet);

        log.info("Master general ledger is created successfully :)");
    }
}

