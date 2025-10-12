package com.gameshop.gameplatform.controllers;

import com.gameshop.gameplatform.models.User;
import com.gameshop.gameplatform.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user.getUsername(), user.getPassword(), user.getRole());
    }

    @PostMapping("/login")
    public Map<String, String> loginUser(@RequestBody User user) {
        String token = userService.loginUser(user.getUsername(), user.getPassword());
        if (token == null) {
            return Map.of("message", "Invalid username or password.");
        }
        return Map.of(
                "message", "Login successful!",
                "token", token
        );
    }
}
