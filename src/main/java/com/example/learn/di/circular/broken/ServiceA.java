package com.example.learn.di.circular.broken;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("di-circular-broken")
@Service
public class ServiceA {
    private final ServiceB serviceB;

    public ServiceA(ServiceB serviceB) {
        this.serviceB = serviceB;
    }

    public String callB() {
        return "A->" + serviceB.name();
    }
}

