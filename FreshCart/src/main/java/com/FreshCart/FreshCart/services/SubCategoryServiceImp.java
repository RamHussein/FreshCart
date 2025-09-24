package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.entity.SubCategory;
import com.FreshCart.FreshCart.repository.SubCategoryRepository;
import com.FreshCart.FreshCart.response.SubCategoryResponse;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
public class SubCategoryServiceImp implements SubCategoryService{
    private final SubCategoryRepository subCategoryRepository;

    public SubCategoryServiceImp(SubCategoryRepository subCategoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    @Transactional
    public List<SubCategoryResponse> getAllSubCategories() {
        return subCategoryRepository.findAll().stream().map(this::convertToSubCategoryResponse).toList();

    }

    @Override
    @Transactional
    public SubCategoryResponse getSpecficSubCategory(long id) {
        return subCategoryRepository.findById(id)
                .map(this::convertToSubCategoryResponse)
                .orElseThrow(() -> new RuntimeException("SubCategory Not Found"));
    }


    private SubCategoryResponse convertToSubCategoryResponse(SubCategory subCategory){
      return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getSlug(), subCategory.getCategory().getName());
    }
}
