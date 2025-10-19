package com.gameshop.gameplatform.services;

import com.gameshop.gameplatform.models.Game;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private CartService cartService;

    public String placeOrder(String username) {
        List<Game> games = cartService.viewCart(username);
        if (games.isEmpty()) {
            return "🛒 Cart is empty for user: " + username;
        }

        double total = games.stream().mapToDouble(Game::getPrice).sum();

        StringBuilder summary = new StringBuilder("🧾 Order Summary for " + username + ":\n");
        for (Game g : games) {
            summary.append("- ").append(g.getTitle())
                    .append(" (").append(g.getGenre())
                    .append("): $").append(g.getPrice()).append("\n");
        }
        summary.append("💰 Total: $").append(total).append("\n");
        summary.append("✅ Order placed successfully!");

        // Clear cart after order
        cartService.clearCart(username);

        return summary.toString();
    }
}
