package com.naijasettlement.wallet.service.impl;

import com.naijasettlement.wallet.dto.request.TransactionRequest;
import com.naijasettlement.wallet.dto.request.TransferRequest;
import com.naijasettlement.wallet.entity.Transaction;
import com.naijasettlement.wallet.entity.Wallet;
import com.naijasettlement.wallet.enums.TransactionType;
import com.naijasettlement.wallet.exception.WalletException;
import com.naijasettlement.wallet.repository.TransactionRepository;
import com.naijasettlement.wallet.repository.WalletRepository;
import com.naijasettlement.wallet.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final WalletRepository walletRepo;
    private final TransactionRepository transactionRepository;

    @Value("${company-gl}")
    private String companyGL;


    @Override
    @Transactional
    public void transact(TransactionRequest request) {
        TransferRequest transferRequest = new TransferRequest();
        transferRequest.setAmount(request.getAmount());
        transferRequest.setReference(request.getReference());

        if(request.getType().equals(TransactionType.CREDIT)){
            transferRequest.setFromWallet(companyGL);
            transferRequest.setToWallet(request.getWalletId());
        }else{
            transferRequest.setToWallet(companyGL);
            transferRequest.setFromWallet(request.getWalletId());
        }

        applyTransaction(transferRequest);
    }

    @Override
    @Transactional
    public void transfer(TransferRequest transferRequest) {
        applyTransaction(transferRequest);
    }

    @Transactional
    private void applyTransaction(TransferRequest transferRequest) {
        boolean existsByReference = transactionRepository.existsByReference(transferRequest.getReference());

        if (existsByReference){
            throw new WalletException(HttpStatus.BAD_REQUEST.value(),
                    String.format("Transaction reference id: %s has been processed",
                            transferRequest.getReference()));
        }

        Wallet fromWallet = walletRepo.findByWalletId(transferRequest.getFromWallet())
                .orElseThrow(() -> new WalletException(HttpStatus.BAD_REQUEST.value(),
                        String.format("Source wallet id: %s does not exist",
                                transferRequest.getFromWallet())));

        Wallet toWallet = walletRepo.findByWalletId(transferRequest.getToWallet())
                .orElseThrow(() -> new WalletException(HttpStatus.BAD_REQUEST.value(),
                        String.format("Destination wallet id: %s does not exist",
                                transferRequest.getToWallet())));

        long newSourceBalance = fromWallet.getBalance() - transferRequest.getAmount();
        if (newSourceBalance < 0) {
            throw new WalletException(HttpStatus.BAD_REQUEST.value(),
                    String.format("%s has insufficient balance", transferRequest.getFromWallet()));
        }
        fromWallet.setBalance(newSourceBalance);
        walletRepo.save(fromWallet);


        long newDestinationBalance = toWallet.getBalance() + transferRequest.getAmount();
        toWallet.setBalance(newDestinationBalance);
        walletRepo.save(toWallet);

        Transaction transaction = new Transaction();
        transaction.setFromWalletId(transferRequest.getFromWallet());
        transaction.setToWalletId(transferRequest.getToWallet());
        transaction.setAmount(transferRequest.getAmount());
        transaction.setReference(transferRequest.getReference());
        transactionRepository.save(transaction);
    }
}
