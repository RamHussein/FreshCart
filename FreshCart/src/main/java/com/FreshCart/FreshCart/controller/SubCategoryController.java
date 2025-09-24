package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.SubCategory;
import com.FreshCart.FreshCart.response.SubCategoryResponse;
import com.FreshCart.FreshCart.services.SubCategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/subCategory")
public class SubCategoryController {
    private final SubCategoryService subCategoryService;

    public SubCategoryController(SubCategoryService subCategoryService) {
        this.subCategoryService = subCategoryService;
    }

    @GetMapping("/getAllSubCategories")
    public List<SubCategoryResponse> getAllSubCategories(){
        return subCategoryService.getAllSubCategories();
    }

    @GetMapping("/getSpecficSubCategory/{id}")
    public SubCategoryResponse getSpecficSubCategory(@Valid @PathVariable long id){
        return subCategoryService.getSpecficSubCategory(id);
    }
}
