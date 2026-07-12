package com.example.monolith;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot";
    }

    @GetMapping("/api/hello")
    public HelloResponse apiHello() {
        return new HelloResponse("Hello from Spring Boot backend", LocalDateTime.now());
    }

    public record HelloResponse(String message, LocalDateTime serverTime) {
    }
}
