package com.example.learn.di.configdemo;

import java.util.UUID;

public class Counter {
    private final String id = UUID.randomUUID().toString();

    public String getId() {
        return id;
    }
}

