package com.example.kaddy.apiResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.Objects;

@Data
@AllArgsConstructor
public class ResponseHandler {

    private String respCode;
    private String respMessage;
    private Map<String, Object> response;

    public static ResponseEntity<ResponseHandler> generateResponse(
            String respCode,
            String getRespMessage,
            Map<String, Object> response,
            HttpStatus status

    ){
        ResponseHandler responseHandler = new ResponseHandler(respCode, getRespMessage, response);
        return new ResponseEntity<>(responseHandler, status);
    }
}
