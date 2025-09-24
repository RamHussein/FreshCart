package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.Brand;
import com.FreshCart.FreshCart.services.BrandService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/brand")
public class BrandController {
    private final BrandService brandService ;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }
    @GetMapping("/getAllBrands")
    public List<Brand> getAllBrands(){
        return brandService.findAllBrands();
    }

    @GetMapping("/findSpecficBrand/{id}")
    public Brand getSpecficBrand(@Valid @PathVariable long id){
        return brandService.findSpecficBrand(id);
    }
}
