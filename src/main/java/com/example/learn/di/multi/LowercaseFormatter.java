package com.example.learn.di.multi;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class LowercaseFormatter implements Formatter {
    @Override
    public String format(String input) {
        return input == null ? null : input.toLowerCase();
    }
}

