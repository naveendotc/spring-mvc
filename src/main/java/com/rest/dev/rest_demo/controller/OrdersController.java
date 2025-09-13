package com.rest.dev.rest_demo.controller;

import com.rest.dev.rest_demo.types.Order;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    private static final AtomicInteger orderId = new AtomicInteger(0);
    private final List<Order> orders = new ArrayList<>();

    @GetMapping
    public List<Order> getOrders(@RequestParam(required = false) final String orderId) {
        if(orderId != null) {
            return orders.stream().filter(order -> order.getOrderId().equals(orderId)).toList();
        }
        return orders;
    }

    @PostMapping
    public Order placeOrder(@RequestBody final Order order) {
        int currentId = orderId.getAndIncrement();
        order.setOrderId(String.valueOf(currentId));
        orders.add(order);
        return order;
    }
}
