package com.naijasettlement.wallet.controller;


import com.naijasettlement.wallet.dto.response.Response;
import com.naijasettlement.wallet.exception.ExceptionController;
import com.naijasettlement.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@CrossOrigin
@RestController
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;
    private final ExceptionController controller;

    @PostMapping("/wallets")
    public Response createWallet() {
        log.info("Initiating wallet creation...");
        return controller.prepareSuccessResponse(walletService.createWallet());
    }

    @GetMapping("/wallets/{id}")
    public Response getWallet(@PathVariable Long id) {
        log.info("Fetching details for wallet: {}", id);
        return  controller.prepareSuccessResponse(walletService.findByWalletId(id));
    }
}
