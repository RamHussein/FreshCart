package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.Category;
import com.FreshCart.FreshCart.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {


    private final CategoryService categoryService;
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    @GetMapping("/getallcategories")
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/getSpecficCategory/{id}")
    public Category getSpecficCategory(@Valid @PathVariable long id){
        return categoryService.getSpecificCategory(id);
    }
}
