package com.example.ratelimiter.limiter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service("tokenBucket")
public class TokenBucketRateLimiter implements RateLimiterService {

    private final StringRedisTemplate redisTemplate;

    @Value("${rate.limit.capacity}")
    private int capacity;

    @Value("${rate.limit.refill-rate}")
    private int refillRate;

    public TokenBucketRateLimiter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public boolean allowRequest(String key) {

        String redisKey = "bucket:" + key;
        long now = Instant.now().getEpochSecond();

        String tokensStr = redisTemplate.opsForHash().get(redisKey, "tokens") != null
                ? redisTemplate.opsForHash().get(redisKey, "tokens").toString()
                : null;

        String timestampStr = redisTemplate.opsForHash().get(redisKey, "timestamp") != null
                ? redisTemplate.opsForHash().get(redisKey, "timestamp").toString()
                : null;

        double tokens = tokensStr != null ? Double.parseDouble(tokensStr) : capacity;
        long lastTime = timestampStr != null ? Long.parseLong(timestampStr) : now;

        long delta = now - lastTime;
        tokens = Math.min(capacity, tokens + delta * refillRate);

        if (tokens < 1) {
            return false;
        }

        tokens -= 1;

        redisTemplate.opsForHash().put(redisKey, "tokens", String.valueOf(tokens));
        redisTemplate.opsForHash().put(redisKey, "timestamp", String.valueOf(now));

        return true;
    }
}
