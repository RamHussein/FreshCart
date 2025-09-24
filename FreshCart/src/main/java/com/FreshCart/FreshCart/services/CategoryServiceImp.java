package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Category;
import com.FreshCart.FreshCart.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService{
    private final CategoryRepository categoryRepository;

    public CategoryServiceImp(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional
    @Override
    public List<Category> getAllCategories() {
        return  categoryRepository.findAll();
    }

    @Override
    @Transactional
    public Category getSpecificCategory(long id) {
        return categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category Not FOund"));
    }


}
