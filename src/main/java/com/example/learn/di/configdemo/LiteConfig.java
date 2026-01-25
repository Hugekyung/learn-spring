package com.example.learn.di.configdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class LiteConfig {

    @Bean(name = "liteCounter")
    public Counter liteCounter() {
        return new Counter();
    }

    @Bean(name = "liteUsesCounter")
    public UsesCounter liteUsesCounter() {
        // proxyBeanMethods=false 이므로, 메서드 직접 호출은 새로운 인스턴스를 생성(컨테이너 바깥)
        return new UsesCounter(liteCounter());
    }
}

