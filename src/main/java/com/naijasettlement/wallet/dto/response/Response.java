package com.naijasettlement.wallet.dto.response;

import lombok.Data;

@Data
public class Response {
    private int responseCode;
    private String responseMessage;
    private Object data;
}
