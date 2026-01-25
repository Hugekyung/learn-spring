package com.example.learn.hello;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class HelloService {
    private static final Logger log = LoggerFactory.getLogger(HelloService.class);

    public String greet(String name) {
        String target = (name == null || name.isBlank()) ? "world" : name.trim();
        LocalDateTime now = LocalDateTime.now();
        Integer number = Math.max(3, 5);
        int x = 1;
        Integer y = null;
        log.info("현재 시간 >");
        log.info(now.toString());
        log.info(String.valueOf(number));
        return "Hello, " + target + "!";
    }
}

