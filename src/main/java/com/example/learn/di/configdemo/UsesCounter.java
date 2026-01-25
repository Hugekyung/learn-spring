package com.example.learn.di.configdemo;

public class UsesCounter {
    private final Counter counter;

    public UsesCounter(Counter counter) {
        this.counter = counter;
    }

    public Counter getCounter() {
        return counter;
    }
}

