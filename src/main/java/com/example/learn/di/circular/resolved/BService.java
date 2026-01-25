package com.example.learn.di.circular.resolved;

import org.springframework.stereotype.Service;

@Service
public class BService implements BPort {
    @Override
    public String name() {
        return "B";
    }
}

