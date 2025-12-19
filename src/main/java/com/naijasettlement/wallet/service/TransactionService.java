package com.naijasettlement.wallet.service;

import com.naijasettlement.wallet.dto.request.TransactionRequest;
import com.naijasettlement.wallet.dto.request.TransferRequest;
import org.springframework.transaction.annotation.Transactional;

public interface TransactionService {
    @Transactional
    void transact(TransactionRequest request);

    @Transactional
    void transfer(TransferRequest transferRequest);
}
