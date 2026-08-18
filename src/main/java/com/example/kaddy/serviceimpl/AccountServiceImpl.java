package com.example.kaddy.serviceimpl;

import com.example.kaddy.dto.AccountDto;
import com.example.kaddy.entity.Account;
import com.example.kaddy.entity.Category;
import com.example.kaddy.exception.AccountCreationException;
import com.example.kaddy.exception.AccountNotFoundException;
import com.example.kaddy.exception.DuplicateAccountException;
import com.example.kaddy.mapper.AccountMapper;
import com.example.kaddy.repository.AccountRepository;
import com.example.kaddy.repository.CategoryRepository;
import com.example.kaddy.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    AccountMapper accountMapper;

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {

        Optional<Account> existingAccount = accountRepository.findByNumber(accountDto.number());
        if (existingAccount.isPresent()){
            throw new  DuplicateAccountException(
                    "Account number already exists: " + accountDto.number()
            );
        }
        Optional<Category> category =  categoryRepository.findById(accountDto.categoryId());
        if (category.isEmpty()) {
            throw new AccountCreationException("Category not found with id: " + accountDto.categoryId());
        }
        try {
            Account account = accountMapper.toEntity(accountDto);
            //it returns the jpa entity after saving

            account.setCategory(category.get());

            Account savedAccount = accountRepository.save(account);
            return accountMapper.toDto(savedAccount);
        }
        catch (AccountCreationException ex){
            throw new AccountCreationException("Failed to create account:  " + ex.getMessage());

        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public AccountDto getAccountByNumber(String number) {

        try {

            Optional<Account> account = accountRepository.findByNumber(number);

            if (account.isPresent()) {

                return accountMapper.toDto(account.get());
            } else {
                throw new AccountNotFoundException("Account not found with number: " + number);
            }
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        try {

            List<Account> accounts = accountRepository.findAll();

            if (accounts == null || accounts.isEmpty()){
                throw new  AccountNotFoundException("No accounts found");
            }

            List<AccountDto> dtos = new ArrayList<>();

            for (Account acc : accounts) {
                dtos.add(accountMapper.toDto(acc));
            }

            return dtos;
        }catch (Exception ex){
            throw ex;
        }
    }

    @Override
    public AccountDto updateAccount(Long id, AccountDto accountDto) {
        try {


            Optional<Account> account = accountRepository.findById(id);
            //Account accountMapperEntity = accountMapper.toEntity(accountDto);
            Optional<Category> category = categoryRepository.findById(accountDto.categoryId());
                if (category.isEmpty()) {
                    throw new AccountNotFoundException("Category not found with id: " + accountDto.categoryId());
                }

            if (account.isPresent() && accountDto != null) {

                Account existingAccount = account.get();
                existingAccount.setNumber(accountDto.number());
                existingAccount.setBalance(accountDto.balance());

                existingAccount.setCategory(category.get());

                Account updatedAccount = accountRepository.save(existingAccount);
                return accountMapper.toDto(updatedAccount);
            } else {
                throw new AccountNotFoundException("Account not found with id: " + id);
            }
        }catch (Exception ex){
            throw ex;
        }
    }

    @Override
    public void deleteAccountById(Long id) {

        Optional<Account> account = accountRepository.findById(id);

        if(account.isPresent()){
            accountRepository.delete(account.get());
        }
        else {
            throw new AccountNotFoundException("Account not found with id: " + id);
        }
    }

    @Override
    public List<AccountDto> getAccountsByCategoryId(Long categoryId) {

        Optional<Category> category = categoryRepository.findById(categoryId);

        if (category == null || category.isEmpty()) {
            throw new AccountNotFoundException("Category not found with id: " + categoryId);
        }

        List<Account> accounts = accountRepository.findByCategoryId(categoryId);

        if (accounts == null || accounts.isEmpty()) {
            throw new AccountNotFoundException("No accounts found for category id: " + categoryId);
        }

        List<AccountDto> dtos = new ArrayList<>();

        for (Account acc : accounts){
            dtos.add(accountMapper.toDto(acc));
        }

        return dtos;
    }
}
