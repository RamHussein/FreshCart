package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category>  getAllCategories();
    Category getSpecificCategory(long id);
}
