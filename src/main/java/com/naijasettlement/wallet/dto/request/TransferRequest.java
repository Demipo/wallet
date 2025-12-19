package com.naijasettlement.wallet.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferRequest {
    @NotBlank(message = "From Wallet cannot be blank")
    private String fromWallet;

    @NotBlank(message = "To Wallet cannot be blank")
    private String toWallet;

    @NotNull(message = "Amount annot be null")
    private long amount;

    @NotBlank(message = "Transaction reference cannot be blank")
    private String reference;
}
