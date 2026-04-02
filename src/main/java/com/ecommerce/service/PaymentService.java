package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.repository.OrderRepository;
import com.stripe.model.Charge;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final OrderRepository orderRepository;

    public String processPayment(Long orderId){
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()->new RuntimeException("Order not found"));

        try {

            Map<String, Object> params = new HashMap<>();
            params.put("amount", (long)(order.getTotalPrice() * 100)); // paise
            params.put("currency", "inr");
            params.put("source", "tok_visa"); // test token
            params.put("description", "Order Payment");

            Charge charge = Charge.create(params);

            if (charge.getStatus().equals("succeeded")) {
                order.setStatus("PAID");
            } else {
                order.setStatus("FAILED");
            }

            orderRepository.save(order);

            return "Payment Success";

        } catch (Exception e) {
            order.setStatus("FAILED");
            orderRepository.save(order);
            throw new RuntimeException("Payment Failed");
        }
    }
}
