package com.example.ratelimiter.limiter;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service("fixedWindow")
public class FixedWindowRateLimiter implements RateLimiterService {

    private final StringRedisTemplate redisTemplate;
    private final int LIMIT = 10;

    public FixedWindowRateLimiter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public boolean allowRequest(String key) {

        String redisKey = "fixed:" + key;

        Long count = redisTemplate.opsForValue().increment(redisKey);

        if (count == 1) {
            redisTemplate.expire(redisKey, Duration.ofSeconds(60));
        }

        return count <= LIMIT;
    }
}
