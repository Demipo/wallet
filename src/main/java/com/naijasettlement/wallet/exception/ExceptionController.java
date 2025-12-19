package com.naijasettlement.wallet.exception;


import com.naijasettlement.wallet.dto.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler({WalletException.class})
    public final ResponseEntity<Response> handleException(Exception ex) {
        if (ex instanceof WalletException) {
            Response response = prepareFailedResponse(Integer.parseInt(ex.getMessage()) , ex.getCause().getMessage());
            return new ResponseEntity<>(response , HttpStatusCode.valueOf(response.getResponseCode()));
        } else {
            Response response = prepareFailedResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public Response prepareFailedResponse(int code, String message) {
        Response response = new Response();
        response.setResponseCode(code);
        response.setResponseMessage(message);
        return response;
    }

    public Response prepareSuccessResponse(Object data) {
        Response response = new Response();
        response.setResponseCode(ResponseCodeAndMessage.SUCCESSFUL.responseCode);
        response.setResponseMessage(ResponseCodeAndMessage.SUCCESSFUL.responseMessage);
        response.setData(data);
        return response;
    }

}

enum ResponseCodeAndMessage {

    SUCCESSFUL(HttpStatus.OK.value(), HttpStatus.OK.name());

    public final int responseCode;
    public final String responseMessage;

    ResponseCodeAndMessage(int responseCode, String responseMessage) {
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
    }
}


