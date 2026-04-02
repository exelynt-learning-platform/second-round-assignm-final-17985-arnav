package com.ecommerce.controller;

import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    //CREATE ORDER
    @PostMapping("/create")
    public Order create(@RequestParam String address){
        return orderService.createOrder(address);
    }

    //GETMAPPING
    @GetMapping
    public List<Order> get(@RequestParam String email){
        return orderService.getOrders(email);
    }
}
