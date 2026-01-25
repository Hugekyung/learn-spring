package com.example.learn.di.configdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = true)
public class ProxiedConfig {

    @Bean(name = "proxiedCounter")
    public Counter proxiedCounter() {
        return new Counter();
    }

    @Bean(name = "proxiedUsesCounter")
    public UsesCounter proxiedUsesCounter() {
        // proxyBeanMethods=true 이므로, 아래 메서드 호출은 컨테이너가 관리하는 싱글톤을 반환
        return new UsesCounter(proxiedCounter());
    }
}

