package com.example.kaddy.exception;

import com.example.kaddy.apiResponse.ResponseHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.nio.file.AccessDeniedException;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final String KEY_MESSAGE = "message";

    @ExceptionHandler(AccountCreationException.class)
    public ResponseEntity<ResponseHandler> handleAccountCreationException(AccountCreationException ex){
        Map<String, Object> resp =new HashMap<>();
        resp.put(KEY_MESSAGE, ex.getMessage());
        return ResponseHandler.generateResponse("01", "Failure", resp, HttpStatus.OK);
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<ResponseHandler> handleAccountNotFoundEException(AccountNotFoundException ex){
        Map<String, Object> resp =new HashMap<>();
        resp.put(KEY_MESSAGE, ex.getMessage());
        return ResponseHandler.generateResponse("01", "Failure", resp, HttpStatus.OK);
    }

    @ExceptionHandler(DuplicateAccountException.class)
    public ResponseEntity<ResponseHandler> handleDuplicateAccountException(DuplicateAccountException ex){
        Map<String, Object> resp = new HashMap<>();
        resp.put(KEY_MESSAGE, ex.getMessage());
        return ResponseHandler.generateResponse("01", "Duplicate account", resp, HttpStatus.OK);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ResponseHandler> handleAccessDeniedException(AccessDeniedException ex){
        Map<String, Object> resp = new HashMap<>();
        resp.put(KEY_MESSAGE, ex.getMessage());
        return ResponseHandler.generateResponse("01", "Access Denied", resp, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseHandler> handleGlobalException(Exception ex){
        Map<String, Object> resp = new HashMap<>();
        resp.put(KEY_MESSAGE, ex.getMessage());
        return ResponseHandler.generateResponse("01", "Internal server error", resp, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
