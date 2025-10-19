package com.gameshop.gameplatform.services;

import com.gameshop.gameplatform.models.*;
import com.gameshop.gameplatform.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {

    @Autowired
    private GameRepository gameRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    // Add game by title and persist in DB
    public String addToCart(String username, String gameTitle) {
        Game game = gameRepository.findByTitle(gameTitle);
        if (game == null) {
            return "❌ Game with title '" + gameTitle + "' not found!";
        }

        // Find or create cart for this user
        Cart cart = cartRepository.findByUsername(username);
        if (cart == null) {
            cart = new Cart();
            cart.setUsername(username);
            cartRepository.save(cart);
        }

        // Create and save new cart item
        CartItem item = new CartItem();
        item.setGame(game);
        item.setCart(cart);
        cartItemRepository.save(item);

        return "✅ '" + game.getTitle() + "' added to " + username + "'s cart.";
    }

    // View all games in a user’s cart
    public List<Game> viewCart(String username) {
        Cart cart = cartRepository.findByUsername(username);
        if (cart == null || cart.getItems().isEmpty()) {
            return new ArrayList<>();
        }

        List<Game> games = new ArrayList<>();
        for (CartItem item : cart.getItems()) {
            games.add(item.getGame());
        }
        return games;
    }

    // Clear cart from DB
    public String clearCart(String username) {
        Cart cart = cartRepository.findByUsername(username);
        if (cart != null) {
            cartRepository.delete(cart);
            return "🗑️ Cart cleared for user: " + username;
        }
        return "⚠️ No cart found for user: " + username;
    }
}
