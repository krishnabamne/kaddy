package com.example.kaddy.mapper;

import com.example.kaddy.dto.CategoryDto;
import com.example.kaddy.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    //Convert Entity to DTO
    public CategoryDto toDto(Category category){
        return new CategoryDto(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }

    //Convert DTO to Entity
    public Category toEntity(CategoryDto categoryDto){
        return new Category(
                categoryDto.getId(),
                categoryDto.getName(),
                categoryDto.getDescription(),
                null // DTO doesn't carry accounts, so pass null for the accounts list
        );
    }
}
