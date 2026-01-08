package com.example.learn.health;

import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Map;

@Service
public class HealthService {
    public Map<String, Object> status() {
        return Map.of(
                "status", "UP",
                "timestamp", OffsetDateTime.now().toString()
        );
    }
}

