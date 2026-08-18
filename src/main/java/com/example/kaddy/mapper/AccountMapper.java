package com.example.kaddy.mapper;

import com.example.kaddy.dto.AccountDto;
import com.example.kaddy.entity.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {



    // Convert Entity to DTO
    public AccountDto toDto(Account account){
        return new AccountDto(
                account.getId(),
                account.getNumber(),
                account.getBalance(),
                account.getCategory() != null ? account.getCategory().getId() : null
        );
    }

    // Convert DTO to Entity
    public Account toEntity(AccountDto accountDto){
        // Account entity has a constructor with 4 params: (Long id, String number, Double balance, Category category).
        // The DTO doesn't carry category, so pass null for the category to match the generated constructor.
        return new Account(
                accountDto.id(),
                accountDto.number(),
                accountDto.balance(),
                null
        );
    }

//    // Convert AccountDto to Account entity
//    public Account toEntity(AccountDto dto) {
//        Account account = new Account();
//        account.setId(dto.getId());
//        account.setNumber(dto.getNumber());
//        account.setType(dto.getType());
//        account.setBalance(dto.getBalance());
//        return account;
//    }
//
//    // Convert Account entity to AccountDto
//    public AccountDto toDto(Account entity) {
//        AccountDto dto = new AccountDto();
//        dto.setId(entity.getId());
//        dto.setNumber(entity.getNumber());
//        dto.setType(entity.getType());
//        dto.setBalance(entity.getBalance());
//        return dto;
//    }
}
