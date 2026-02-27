package com.example.ratelimiter.filter;

import com.example.ratelimiter.limiter.RateLimiterService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@Component
public class RateLimiterFilter extends OncePerRequestFilter {

    private final RateLimiterService rateLimiter;

    public RateLimiterFilter(@Qualifier("tokenBucket") RateLimiterService rateLimiter) {
        this.rateLimiter = rateLimiter;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String apiKey = request.getHeader("X-API-KEY");

        if (apiKey == null || !rateLimiter.allowRequest(apiKey)) {
            throw new RateLimitExceededException("API rate limit exceeded for this client");
        }

        filterChain.doFilter(request, response);
    }
}
