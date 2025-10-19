// ========================
// PACKAGE DECLARATION
// ========================
// This class lives under the "repositories" package,
// where we keep all database access logic.
package com.gameshop.gameplatform.repositories;

// ========================
// IMPORTS
// ========================
import com.gameshop.gameplatform.models.Game; // The JPA entity we want to manage
import org.springframework.data.jpa.repository.JpaRepository; // Spring Data interface for DB operations
import org.springframework.stereotype.Repository; // Marks this as a Spring-managed bean

// ========================
// REPOSITORY INTERFACE
// ========================
// @Repository tells Spring that this is a DAO (Data Access Object).
// It will be auto-detected during component scanning and injected where needed.
@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    /*
     * We don’t need to write implementation code!
     * By extending JpaRepository<Game, Long>, we inherit ready-to-use CRUD methods:
     *
     *  - save(Game game)       → insert or update a game
     *  - findById(Long id)     → get one game by ID
     *  - findAll()             → get all games
     *  - deleteById(Long id)   → delete a game
     *  - count()               → number of games in the DB
     *
     * Spring Data JPA generates the implementation automatically at runtime.
     *
     * Why <Game, Long>?
     *   - Game → the entity type (table we’re working with)
     *   - Long → the type of the entity’s primary key (the "id" field in Game)
     */

    // You can also define custom query methods just by naming convention:
    // Example: List<Game> findByGenre(String genre);
    // Spring will generate the SQL automatically (SELECT * FROM games WHERE genre = ?)
    Game findByTitle(String title);
}
