package com.naijasettlement.wallet.exception;

public class WalletException extends RuntimeException {

    public WalletException(int responseCode, String responseMessage) {
        super(String.valueOf(responseCode), new Throwable(responseMessage));
    }

}
