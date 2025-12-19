package com.naijasettlement.wallet.service;

import com.naijasettlement.wallet.entity.Wallet;

public interface WalletService {
    Wallet createWallet();
    Wallet findByWalletId(Long id);
}
