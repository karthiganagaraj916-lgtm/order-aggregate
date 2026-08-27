package com.example.order_aggregate.controller;

import com.example.order_aggregate.model.Address;
import com.example.order_aggregate.model.Order;
import com.example.order_aggregate.model.OrderItem;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
public class OrderController {

    @GetMapping("/order")
    public Order getOrder() {

        Address address = new Address(
                "12 Main Road",
                "Madurai",
                "Tamil Nadu",
                "625001"
        );

        OrderItem item1 = new OrderItem(101, "Laptop", 1, 50000);

        OrderItem item2 = new OrderItem(102, "Mouse", 2, 500);

        return new Order(
                1,
                "Karthiga",
                Arrays.asList(item1, item2),
                address
        );
    }
}