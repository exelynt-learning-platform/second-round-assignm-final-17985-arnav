package com.ecommerce.service;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.User;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.security.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;

    //GET USER CART
    public Cart getCart(){

        String email = SecurityUtil.getLoggedInUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        return cartRepository.findByUser(user)
                .orElseGet(()->{
                    Cart cart = new Cart();
                    cart.setUser(user);
                    return cartRepository.save(cart);
                });

    }

    // ADD TO CART
    public Cart addToCart(Long productId, int quantity) {

        Cart cart = getCart();

        Product product = productRepository.findById(productId)
                .orElseThrow();

        CartItem item = new CartItem();
        item.setProduct(product);
        item.setQuantity(quantity);
        item.setCart(cart);

        if(cart.getItems()==null){
            cart.setItems(new ArrayList<>());
        }

        cart.getItems().add(item);

        return cartRepository.save(cart);
    }

    //REMOVE ITEM
    public Cart removeItem(Long itemId){
        cartRepository.deleteById(itemId);
        return null;
    }

    //UPDATE CART
    public Cart updateQuantity(Long itemId, int quantity) {

        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setQuantity(quantity);
        cartItemRepository.save(item);

        return item.getCart();
    }
}
