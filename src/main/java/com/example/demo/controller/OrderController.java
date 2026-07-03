package com.example.demo.controller;

import com.example.demo.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class OrderController {

    List<Order> orders = new ArrayList<>();

    @PostMapping("/order")
    public String placeOrder(@RequestBody Order order) {

        orders.add(order);

        System.out.println("Order received: "
                + order.getFoodName()
                + " ₹"
                + order.getPrice());

        return "Order saved successfully!";
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return orders;
    }
}
