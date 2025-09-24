package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.response.ProductResponse;
import com.FreshCart.FreshCart.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService ;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/getAllProducts")
    public List<ProductResponse> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, @RequestParam(required = false)
    String keyword, @RequestParam(required = false) String brand, @RequestParam(required = false) String category, @RequestParam(required = false) Double minPrice, @RequestParam(required = false) Double maxPrice ) {
        return productService.getAllProducts(page, size, keyword, brand, category, minPrice, maxPrice);
    }

    @GetMapping("/getProduct/{id}")
    public ProductResponse getSpecficProduct(@Valid @PathVariable long id) {
        return productService.getSpecificProduct(id);
    }
    }
