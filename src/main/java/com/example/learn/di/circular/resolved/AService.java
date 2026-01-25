package com.example.learn.di.circular.resolved;

import org.springframework.stereotype.Service;

@Service
public class AService {
    private final BPort bPort;

    public AService(BPort bPort) {
        this.bPort = bPort;
    }

    public String callB() {
        return "A->" + bPort.name();
    }
}

