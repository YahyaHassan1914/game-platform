// ========================
// PACKAGE DECLARATION
// ========================
// Define the package (folder structure) where this class belongs.
// Helps organize your project into modules (models, repositories, controllers, etc.)
package com.gameshop.gameplatform.models;

// Importing Jakarta Persistence API (JPA) annotations for mapping Java objects to database tables
import jakarta.persistence.*;

// ========================
// ENTITY CLASS: Game
// This class will be mapped to a database table "games"
// ========================
@Entity                      // Marks this class as a JPA entity (database table)
@Table(name = "games")       // Explicitly sets the table name to "games"
public class Game {

    // ----------------------
    // Primary Key (ID column)
    // ----------------------
    @Id                                          // Marks this field as the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Strategy.IDENTITY → auto-increment in the database
    private Long id;

    // ----------------------
    // Title column
    // ----------------------
    @Column(nullable = false)   // Cannot be null in DB
    private String title;       // Maps to "title" column

    // ----------------------
    // Other columns
    // ----------------------
    private String genre;       // Maps to "genre" column (nullable by default)
    private Double price;       // Maps to "price" column (nullable by default)

    // ----------------------
    // Constructors
    // ----------------------
    public Game() {}  // Default constructor (needed by JPA)

    // Parameterized constructor for convenience when creating new objects
    public Game(String title, String genre, Double price) {
        this.title = title;
        this.genre = genre;
        this.price = price;
    }

    // ----------------------
    // Getters & Setters
    // Allow controlled access to private fields
    // ----------------------

    // Primary key (ID)
    public Long getId() { return id; }

    // Title
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    // Genre
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    // Price
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
