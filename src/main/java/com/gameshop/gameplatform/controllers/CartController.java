package com.gameshop.gameplatform.controllers;

import com.gameshop.gameplatform.models.Game;
import com.gameshop.gameplatform.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // Add a game by title to a user's cart
    @PostMapping("/add/{username}/{gameTitle}")
    public String addToCart(@PathVariable String username, @PathVariable String gameTitle) {
        return cartService.addToCart(username, gameTitle);
    }

    // View all games in a user's cart
    @GetMapping("/{username}")
    public List<Game> viewCart(@PathVariable String username) {
        return cartService.viewCart(username);
    }

    // Clear a user's cart
    @DeleteMapping("/clear/{username}")
    public String clearCart(@PathVariable String username) {
        return cartService.clearCart(username);
    }
}
