package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Brand;
import com.FreshCart.FreshCart.repository.BrandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BrandServiceImp implements BrandService {
    private final BrandRepository brandRepository;

    public BrandServiceImp(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    @Transactional
    public List<Brand> findAllBrands() {
        return brandRepository.findAll() ;
    }

    @Override
    public Brand findSpecficBrand(long id) {
        return brandRepository.findById(id).orElseThrow(()->  new RuntimeException("Brand not found"));
    }


}
