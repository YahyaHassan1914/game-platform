package com.gameshop.gameplatform.controllers;

import com.gameshop.gameplatform.models.Greeting;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController   // Marks this class as a REST controller
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Home Root";
    }

    @GetMapping("/hello")   // Maps GET request to /hello
    public String sayHello() {
        return "Hello, World! 👋";
    }

    @GetMapping(value = "/hello", params = "name")   // Maps GET request to /greet
    public Greeting greet(@RequestParam(defaultValue = "Guest") String name) {
        String message = "Hello, " + name + "! 👋";
        return new Greeting(message);
    }
}
