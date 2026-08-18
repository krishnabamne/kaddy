package com.example.kaddy.serviceimpl;

import com.example.kaddy.dto.CategoryDto;
import com.example.kaddy.entity.Category;
import com.example.kaddy.exception.AccountNotFoundException;
import com.example.kaddy.mapper.CategoryMapper;
import com.example.kaddy.repository.CategoryRepository;
import com.example.kaddy.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public CategoryDto addCategory(CategoryDto categoryDto) {

       Category category = categoryMapper.toEntity(categoryDto);
       Category savedCategory = categoryRepository.save(category);
       return categoryMapper.toDto(savedCategory);

    }

    @Override
    public CategoryDto getCategoryById(Long CategoryId) {

       Optional<Category> category = categoryRepository.findById(CategoryId);

       if (category.isPresent()){
           return categoryMapper.toDto(category.get() );
       }
       else {
           throw new AccountNotFoundException("Category not found with id: " + CategoryId);
       }
    }

    @Override
    public List<CategoryDto> getAllCategories() {

        try {


            List<Category> categories = categoryRepository.findAll();

            if (categories == null || categories.isEmpty()) {
                throw new AccountNotFoundException("No categories found");
            }

            List<CategoryDto> dtos = new ArrayList<>();

            for (Category cat : categories) {
                dtos.add(categoryMapper.toDto(cat));
            }
            return dtos;
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {

        try {
               Optional<Category> category = categoryRepository.findById(id);

               if (category.isPresent() && categoryDto!=null){
                   Category existingCategory = category.get();

                   existingCategory.setName(categoryDto.getName());
                   existingCategory.setDescription(categoryDto.getDescription());
                   Category updatedCategory = categoryRepository.save(existingCategory);

                   return categoryMapper.toDto(updatedCategory);
               }else {
                     throw new AccountNotFoundException("Category not found with id: " + id);
               }

        }catch (Exception ex){
            throw ex;
        }
    }

    @Override
    public void deleteCategoryById(Long CategoryId) {

        Optional<Category> category = categoryRepository.findById(CategoryId);

        try {

            if (category.isPresent()) {
                categoryRepository.delete(category.get());
            }else {
                throw new AccountNotFoundException("Category not found with id: " + CategoryId);
            }

        }catch (Exception ex){
            throw ex;
        }
    }
}
