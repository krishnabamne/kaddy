package com.example.kaddy.dto;

public record AccountDto(Long id,
                         String number,
                         Double balance,
                         Long categoryId,
                         String mail) {
}
