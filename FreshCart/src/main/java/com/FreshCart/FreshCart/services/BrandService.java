package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Brand;

import java.util.List;

public interface BrandService {

    List<Brand> findAllBrands();
    Brand findSpecficBrand(long id);
}
