package com.naijasettlement.wallet.dto.request;

import com.naijasettlement.wallet.enums.TransactionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {
    @NotBlank(message = "Wallet id cannot be blank")
    private String walletId;

    @NotNull(message = "Amount cannot be null")
    private Long amount;

    @NotBlank(message = "Transaction reference cannot be blank")
    private String reference;

    @NotNull(message = "Transaction type cannot be blank")
    @Enumerated(EnumType.STRING)
    private TransactionType type;


}
