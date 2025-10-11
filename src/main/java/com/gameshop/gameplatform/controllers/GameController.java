// ========================
// PACKAGE DECLARATION
// ========================
// This class belongs to the "controllers" package,
// where we expose REST endpoints for the outside world.
package com.gameshop.gameplatform.controllers;

// ========================
// IMPORTS
// ========================
import com.gameshop.gameplatform.models.Game;             // Our JPA entity
import com.gameshop.gameplatform.repositories.GameRepository; // DAO layer for DB operations
import org.springframework.beans.factory.annotation.Autowired; // For dependency injection
import org.springframework.web.bind.annotation.*;       // REST controller + mappings
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

// ========================
// CONTROLLER CLASS
// ========================
// @RestController → Marks this class as a REST endpoint (returns JSON by default).
// @RequestMapping("/games") → All endpoints here will be prefixed with /games.
@RestController
@RequestMapping("/games")
public class GameController {

    // ========================
    // DEPENDENCY INJECTION
    // ========================
    // @Autowired → Tells Spring to inject an instance of GameRepository automatically.
    @Autowired
    private GameRepository gameRepository;

    // ========================
    // READ: GET all games
    // ========================
    // Maps GET /games
    // Returns a list of all Game objects from the DB.
    @GetMapping
    public List<Game> getAllGames() {
        return gameRepository.findAll(); // Uses JpaRepository built-in method
    }

    // ========================
    // READ: GET a single game by ID
    // ========================
    // Maps GET /games/{id}
    // @PathVariable → Extracts {id} from the URL
    // findById(id).orElse(null) → If not found, return null (later we can handle better errors).
    @GetMapping("/{id}")
    public Game getGameById(@PathVariable Long id) {
        return gameRepository.findById(id).orElse(null);
    }

    // ========================
    // CREATE: Add a new game
    // ========================
    // Maps POST /games
    // @RequestBody → Maps JSON request body to a Game object
    // save(game) → Inserts new record (or updates if ID already exists).
    @PostMapping
    public String createGame(HttpServletRequest request,@RequestBody Game game)
    {
        String role = (String) request.getAttribute("role");

        if (role == null || !role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: only admins can add games.";
        }

        gameRepository.save(game);
        return "Game added successfully!";
    }


    // ========================
    // UPDATE: Modify existing game
    // ========================
    // Maps PUT /games/{id}
    // First find game by ID → If found, update fields → save() new state.
    @PutMapping("/{id}")
    public Game updateGame(@PathVariable Long id, @RequestBody Game updatedGame) {
        return gameRepository.findById(id).map(game -> {
            game.setTitle(updatedGame.getTitle());
            game.setGenre(updatedGame.getGenre());
            game.setPrice(updatedGame.getPrice());
            return gameRepository.save(game); // Save updated record
        }).orElse(null); // If not found, return null
    }

    // ========================
    // DELETE: Remove a game
    // ========================
    // Maps DELETE /games/{id}
    // deleteById(id) → Removes record from DB.
    // Returns a simple success message (later we could return HTTP 204).
    @DeleteMapping("/{id}")
    public String deleteGame(@PathVariable Long id) {
        gameRepository.deleteById(id);
        return "Game deleted successfully!";
    }
}
