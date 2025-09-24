package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.repository.ProductRepository;
import com.FreshCart.FreshCart.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.StreamSupport;
@Service
public class ProductServiceImp implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImp(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts(int page, int size, String keyword,
                                                String brand, String category, Double minPrice, Double maxPrice) {


        Pageable pageable = PageRequest.of(page, size);
        Specification<Product> spec = Specification.allOf();
        spec = spec.and((keyword != null && !keyword.isEmpty())
                        ? (root, query, cb) -> cb.like(cb.lower(root.get("title")), "%" + keyword.toLowerCase() + "%")
                        : null
        );
        spec = spec.and((brand != null && !brand.isEmpty())
                ? (root, query, cb) -> cb.equal(cb.lower(root.get("brand").get("name")),   brand.toLowerCase()) : null );
spec = spec.and((category != null &&  !category.isEmpty()) ?
        (root, query, cb) -> cb.equal(cb.lower(root.get("category").get("name")), category.toLowerCase()) : null);

spec = spec.and((minPrice != null) ? (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("price"), minPrice) : null );
        spec = spec.and((maxPrice != null) ? (root, query, cb) -> cb.lessThanOrEqualTo(root.get("price"), maxPrice) : null );

        Page<Product> productpage = productRepository.findAll(spec, pageable);
        if (productpage.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No products found for the given filters");
        }
        return productpage.getContent().stream().map(this::convertToProductResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getSpecificProduct(long id) {

        return productRepository.findById(id)
                .map(this::convertToProductResponse)
                .orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    private ProductResponse convertToProductResponse(Product product){
return new ProductResponse(product.getId(), product.getTitle(),
        product.getDescription(), product.getPrice(), product.getQuantity(), product.getSold(), product.getImageCover(), product.getCreatedAt(),
        product.getUpdatedAt(), new ArrayList<>(product.getImages()), product.getRatingsQuantity(), product.getRatingsAverage(), product.getCategory().getName(), product.getSubCategory().getName(), product.getBrand().getName());
    }
}
