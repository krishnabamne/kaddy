package com.example.kaddy.apiResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

//I am not using this class because I am not able to make variable private
public record RespHandler(String respCode,
                          String respMessage,
                          Map<String, Object> response) {

    public static ResponseEntity<ResponseHandler> resp (
            String respCode,
            String respMessage,
            Map<String, Object> response,
            HttpStatus status
    ) {
        ResponseHandler responseHandler = new ResponseHandler(respCode, respMessage, response);
        return new ResponseEntity<>(responseHandler, status);
    }
}
