package com.example.learn.di.multi;

import org.springframework.stereotype.Component;

@Component("upperFormatter")
public class UppercaseFormatter implements Formatter {
    @Override
    public String format(String input) {
        return input == null ? null : input.toUpperCase();
    }
}

