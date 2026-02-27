package com.example.ratelimiter.limiter;

public interface RateLimiterService {
    boolean allowRequest(String key);
}
