package com.ecommerce.service;

import com.ecommerce.entity.*;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.security.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    //CREATE ORDER FROM CART
    public Order createOrder(String address){

        String email = SecurityUtil.getLoggedInUserEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow();

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(()->new RuntimeException("Cart is Empty"));

        Order order = new Order();
        order.setUser(user);
        order.setStatus("CREATED");
        order.setShippingAddress(address);

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        if(cart.getItems()==null || cart.getItems().isEmpty()){
            throw new RuntimeException("cart is empty , cannot create order");
        }

        for(CartItem cartItem:cart.getItems()){
            OrderItem item = new OrderItem();
            item.setProduct(cartItem.getProduct());
            item.setQuantity(cartItem.getQuantity());
            item.setPrice(cartItem.getProduct().getPrice());
            item.setOrder(order);

            total += cartItem.getQuantity()*cartItem.getProduct().getPrice();

            orderItems.add(item);
        }
        order.setItems(orderItems);
        order.setTotalPrice(total);

        return orderRepository.save(order);
    }

    //GET USER ORDERS
    public List<Order> getOrders(String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow();

        return orderRepository.findByUser(user);
    }
}
