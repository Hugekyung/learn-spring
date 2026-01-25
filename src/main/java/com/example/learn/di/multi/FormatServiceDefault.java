package com.example.learn.di.multi;

import org.springframework.stereotype.Service;

@Service
public class FormatServiceDefault {
    private final Formatter formatter;

    public FormatServiceDefault(Formatter formatter) {
        this.formatter = formatter; // @Primary 가 주입됨
    }

    public String format(String input) {
        return formatter.format(input);
    }
}

