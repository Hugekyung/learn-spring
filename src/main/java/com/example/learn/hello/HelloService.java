package com.example.learn.hello;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String greet(String name) {
        String target = (name == null || name.isBlank()) ? "world" : name.trim();
        return "Hello, " + target + "!";
    }
}

