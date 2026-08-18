package com.example.kaddy.controller;

import com.example.kaddy.apiResponse.ResponseHandler;
import com.example.kaddy.dto.AccountDto;
import com.example.kaddy.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    AccountService accountService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<ResponseHandler> createAccount(@RequestBody AccountDto accountDto){

        //return saved dto account
       AccountDto savedAccount = accountService.createAccount(accountDto);

       return ResponseHandler.generateResponse("00", "Account created successfully",
               Map.of( "account", savedAccount), HttpStatus.CREATED);

    }

    @GetMapping("/{number}")
    public ResponseEntity<ResponseHandler> getAccountByNumber(@PathVariable String number){
      AccountDto accountDto =  accountService.getAccountByNumber(number);
      return ResponseHandler.generateResponse("00", "Fetch account by number successful",
              Map.of("account", accountDto), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseHandler> getAllAccounts(){
          List<AccountDto> accountDtos = accountService.getAllAccounts();
          return ResponseHandler.generateResponse("00", "Fetch all accounts successful",
                  Map.of("accounts", accountDtos), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseHandler> updateAccount(@PathVariable Long id,
                                                         @RequestBody AccountDto accountDto){
      AccountDto accountDtos =  accountService.updateAccount(id, accountDto);
      return ResponseHandler.generateResponse("00","Account updated successfully",
          Map.of("account", accountDtos), HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseHandler> deleteAccountById(@PathVariable Long id){

        accountService.deleteAccountById(id);

        return ResponseHandler.generateResponse("00", "Account deleted successfully",
                Map.of("id", id), HttpStatus.OK);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ResponseHandler> getAccountByCategoryId(@PathVariable Long categoryId){
        List<AccountDto> accountDtos  = accountService.getAccountsByCategoryId(categoryId);
        return ResponseHandler.generateResponse("00", "Fetch accounts by category id successful",
                Map.of("accounts", accountDtos), HttpStatus.OK);
    }
}
