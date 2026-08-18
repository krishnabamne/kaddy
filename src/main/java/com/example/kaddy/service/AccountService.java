package com.example.kaddy.service;


import com.example.kaddy.dto.AccountDto;

import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountByNumber(String number);

    List<AccountDto> getAllAccounts();

    AccountDto updateAccount(Long id, AccountDto accountDto);

    void deleteAccountById(Long id);

    List<AccountDto> getAccountsByCategoryId(Long categoryId);

}
