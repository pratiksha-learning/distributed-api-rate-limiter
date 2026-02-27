package com.example.ratelimiter.exception;

import com.example.ratelimiter.model.RateLimitResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RateLimitExceededException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public RateLimitResponse handleRateLimitExceeded(RateLimitExceededException ex) {

        return new RateLimitResponse(
                429,
                "Too Many Requests",
                ex.getMessage()
        );
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public RateLimitResponse handleGenericException(Exception ex) {

        return new RateLimitResponse(
                500,
                "Internal Server Error",
                ex.getMessage()
        );
    }
}
