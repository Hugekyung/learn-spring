package com.example.learn.di.multi;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class FormatServiceUpper {
    private final Formatter formatter;

    public FormatServiceUpper(@Qualifier("upperFormatter") Formatter formatter) {
        this.formatter = formatter;
    }

    public String format(String input) {
        return formatter.format(input);
    }
}

