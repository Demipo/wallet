package com.naijasettlement.wallet.service.impl;

import com.naijasettlement.wallet.entity.Wallet;
import com.naijasettlement.wallet.exception.WalletException;
import com.naijasettlement.wallet.repository.WalletRepository;
import com.naijasettlement.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    private final ThreadLocal<Integer> WALLET_ID_LENGTH = ThreadLocal.withInitial(() -> 10);

    @Override
    @Transactional
    public Wallet createWallet() {
        Wallet wallet = new Wallet();
        wallet.setBalance(0L);
        wallet.setWalletId(generateWalletId(WALLET_ID_LENGTH.get())); //todo check if already exists

        log.info("Wallet to be persisted...");

        return walletRepository.save(wallet);
    }

    @Override
    public Wallet findByWalletId(Long id) {
        return walletRepository.findById(id).orElseThrow(
                () -> new WalletException(HttpStatus.NOT_FOUND.value(),
                        String.format("Wallet id: %s was not found", id)));
    }

    public static String generateWalletId(int length) {
        String digits = "0123456789";
        Random random = new Random();
        StringBuilder walletIdBuilder = new StringBuilder();

        for (int i = 0; i < length; i++) {
            walletIdBuilder.append(digits.charAt(random.nextInt(digits.length())));
        }

        return walletIdBuilder.toString();
    }

}


