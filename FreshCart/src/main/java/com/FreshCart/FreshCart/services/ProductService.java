package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.response.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
List<ProductResponse> getAllProducts(int page, int size, String keyword,
                                      String brand, String category, Double minPrice, Double maxPrice);
    ProductResponse getSpecificProduct(long id);
}
