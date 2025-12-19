package com.naijasettlement.wallet.controller;

import com.naijasettlement.wallet.dto.response.Response;
import com.naijasettlement.wallet.dto.request.TransactionRequest;
import com.naijasettlement.wallet.dto.request.TransferRequest;
import com.naijasettlement.wallet.exception.ExceptionController;
import com.naijasettlement.wallet.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final ExceptionController controller;

    @PostMapping("/transactions")
    public Response transact(@RequestBody @Valid TransactionRequest request) {
        log.info("Initiating transact for wallet: {}", request.getWalletId());

        transactionService.transact(request);
        return controller.prepareSuccessResponse("Transaction completed successfully");
    }

    @PostMapping("/transfers")
    public Response transfer(@RequestBody @Valid TransferRequest request) {
        log.info("Initiating wallet: {}  to wallet: {} transfer", request.getFromWallet(), request.getFromWallet());

        transactionService.transfer(request);
        return controller.prepareSuccessResponse("Peer wallet transfer completed successfully");
    }
}
