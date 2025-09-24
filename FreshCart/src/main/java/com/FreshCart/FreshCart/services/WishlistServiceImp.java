package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Product;
import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.entity.Wishlist;
import com.FreshCart.FreshCart.repository.ProductRepository;
import com.FreshCart.FreshCart.repository.UserRepository;
import com.FreshCart.FreshCart.repository.WishlistRepository;
import com.FreshCart.FreshCart.response.ProductResponse;
import com.FreshCart.FreshCart.util.FindAutheticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WishlistServiceImp implements WishlistService {
private final FindAutheticatedUser findAutheticatedUser;
private final WishlistRepository wishlistRepository;
private final ProductRepository productRepository;

    public WishlistServiceImp(FindAutheticatedUser findAutheticatedUser, WishlistRepository wishlistRepository , ProductRepository productRepository) {
        this.findAutheticatedUser = findAutheticatedUser;
        this.wishlistRepository = wishlistRepository;
        this.productRepository = productRepository;
    }



    @Override
    @Transactional
    public void addToWishlist(long productId) {

         User currentUser = findAutheticatedUser.getAuthenticatedUser();

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"No address found"));

        boolean existedProduct = wishlistRepository.findByUserAndProduct(currentUser, product).isPresent();
        if (!existedProduct) {
            Wishlist wishlist = new Wishlist(currentUser, 0, product);
            wishlistRepository.save(wishlist);
        }




    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getUserWishList() {
        User currentUser = findAutheticatedUser.getAuthenticatedUser();
        if(wishlistRepository.findByUser(currentUser).isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Wishlist is empty");
        }
        return wishlistRepository.findByUser(currentUser).stream().map(this:: convertToProductResponse).toList();
    }

    @Override
    @Transactional
    public void deleteProductfromWishlist(long productId) {
        User currentUser = findAutheticatedUser.getAuthenticatedUser();
        if(wishlistRepository.findByUser(currentUser).isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Wishlist is empty");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));
        Wishlist wishlist = wishlistRepository.findByUserAndProduct(currentUser, product)    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not in wishlist"));
        wishlistRepository.delete(wishlist);




    }


    private ProductResponse convertToProductResponse(Wishlist wishlist){
        return new ProductResponse(wishlist.getProduct().getId(), wishlist.getProduct().getTitle(),
                wishlist.getProduct().getDescription(), wishlist.getProduct().getPrice(), wishlist.getProduct().getSold(), wishlist.getProduct().getQuantity(), wishlist.getProduct().getImageCover(), wishlist.getProduct().getCreatedAt(),
                wishlist.getProduct().getUpdatedAt(), new ArrayList<>(wishlist.getProduct().getImages()), wishlist.getProduct().getRatingsQuantity(), wishlist.getProduct().getRatingsAverage(), wishlist.getProduct().getCategory().getName(), wishlist.getProduct().getSubCategory().getName(), wishlist.getProduct().getBrand().getName());
    }
}
