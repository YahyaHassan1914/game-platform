package com.gameshop.gameplatform.controllers;



import com.gameshop.gameplatform.models.User;
import com.gameshop.gameplatform.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

//for jwt
import com.gameshop.gameplatform.security.jwtUtil;
import com.gameshop.gameplatform.security.SecurityConfig;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;
import java.util.List;
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;
    @Autowired jwtUtil jwtutil;
    @Autowired
    private BCryptPasswordEncoder encoder;

    // Signup endpoint
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already registered!";
        }

        // Encrypt the password before saving
        user.setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);
        return "User registered successfully!";
    }

    // Login endpoint
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isEmpty()) return "Invalid email or password";

        User found = existingUser.get();
        if (!encoder.matches(user.getPassword(), found.getPassword())) {
            return "Invalid email or password";
        }

        String token = jwtutil.generateToken(found.getEmail() , found.getRole());
        return "JWT Token: " + token;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable long id) {
        userRepository.deleteById(id);
        return "User deleted successfully!";
    }
}
