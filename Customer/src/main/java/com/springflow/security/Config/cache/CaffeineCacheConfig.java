package com.springflow.security.Config.cache;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class CaffeineCacheConfig {

    @Bean
    public CacheManager cacheManager() {

        CaffeineCacheManager cacheManager = new CaffeineCacheManager("roles");

        cacheManager.setCaffeine(Caffeine.newBuilder().maximumSize(500).expireAfterWrite(30, TimeUnit.MINUTES).recordStats());

        return cacheManager;
    }
}