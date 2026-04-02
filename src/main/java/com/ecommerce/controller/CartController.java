package com.ecommerce.controller;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.entity.Cart;
import com.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    //GET CART
    @GetMapping
    public Cart getCart(){
        return cartService.getCart();
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> add(@RequestParam Long productId,
                                           @RequestParam int quantity){
        Cart cart = cartService.addToCart(productId,quantity);
        return ResponseEntity.ok(new ApiResponse("Item added successfully",cart));
    }

    // REMOVE ITEM
    @DeleteMapping("/remove/{itemId}")
    public String remove(@PathVariable Long itemId) {
        cartService.removeItem(itemId);
        return "Item removed";
    }

    //UPDATE ITEM
    @PutMapping("/update")
    public Cart update(@RequestParam Long itemId,
                       @RequestParam int quantity) {

        return cartService.updateQuantity(itemId, quantity);
    }
}