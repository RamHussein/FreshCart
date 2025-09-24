package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.entity.SubCategory;
import com.FreshCart.FreshCart.response.ProductResponse;
import com.FreshCart.FreshCart.response.SubCategoryResponse;

import java.util.List;

public interface SubCategoryService {
    List<SubCategoryResponse> getAllSubCategories();
    SubCategoryResponse getSpecficSubCategory(long id);
}
