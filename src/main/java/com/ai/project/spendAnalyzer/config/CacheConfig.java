package com.ai.project.spendAnalyzer.config;

import com.ai.project.spendAnalyzer.response.AnalyticsResponse;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class CacheConfig {

    @Bean
    public Cache<String, AnalyticsResponse> analyticsCache() {
        return Caffeine.newBuilder()
                .maximumSize(1000)
                .expireAfterWrite(10, TimeUnit.MINUTES) // TTL
                .recordStats() // optional (debugging)
                .build();
    }
}
