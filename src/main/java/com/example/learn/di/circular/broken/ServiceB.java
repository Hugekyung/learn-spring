package com.example.learn.di.circular.broken;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("di-circular-broken")
@Service
public class ServiceB {
    private final ServiceA serviceA;

    public ServiceB(ServiceA serviceA) {
        this.serviceA = serviceA;
    }

    public String name() {
        return "B";
    }
}

