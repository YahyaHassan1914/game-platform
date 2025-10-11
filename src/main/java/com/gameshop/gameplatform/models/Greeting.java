// ========================
// PACKAGE DECLARATION
// ========================
// Define the package (folder structure) where this class belongs
// "models" usually contains simple data structures (POJOs = Plain Old Java Objects)
package com.gameshop.gameplatform.models;

// ========================
// SIMPLE DATA MODEL: Greeting
// Represents a response message object
// ========================
public class Greeting {

    // ----------------------
    // Fields (class variables)
    // ----------------------
    private String message;   // Holds the greeting message (e.g., "Hello, Guest!")

    // ----------------------
    // Constructor
    // ----------------------
    // Called when you create a new Greeting object
    // Example: new Greeting("Hello, Yahya!")
    public Greeting(String message) {
        this.message = message;
    }

    // ----------------------
    // Getter
    // ----------------------
    // Provides *read-only* access to the private field
    // Required for JSON serialization (Spring converts this into JSON automatically)
    public String getMessage() {
        return message;
    }

    // ----------------------
    // Setter
    // ----------------------
    // Allows changing the field after object creation
    // Not strictly necessary here, but it's common practice in JavaBeans
    public void setMessage(String message) {
        this.message = message;
    }
}
