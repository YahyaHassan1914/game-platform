package com.gameshop.gameplatform.controllers;

import com.gameshop.gameplatform.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Place an order for a specific user
    @PostMapping("/place/{username}")
    public String placeOrder(@PathVariable String username) {
        return orderService.placeOrder(username);
    }
}
