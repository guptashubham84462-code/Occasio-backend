package com.occasio.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.occasio.dto.common.ApiErrorResponse;
import com.occasio.enums.ErrorCode;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Clock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Fixed one-minute window per client IP and endpoint. Abuse-prone POST endpoints only.
 * Counters are in memory, so this protects a single instance. Use a shared store (for example
 * Redis) when running several instances. Behind a proxy, configure forwarded headers before
 * trusting client IPs; X-Forwarded-For is not trusted here.
 */
@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private static final long WINDOW_MILLIS = 60_000L;

    /** Requests per minute per IP, keyed by path below the /api context. */
    private static final Map<String, Integer> LIMITS = Map.of(
            "/auth/register", 5,
            "/auth/login", 10,
            "/auth/admin/login", 10,
            "/auth/verify-otp", 10,
            "/auth/resend-otp", 5,
            "/auth/forgot-password", 5,
            "/auth/reset-password", 10,
            "/organizer/scan", 60);

    private final Clock clock;
    private final ObjectMapper objectMapper;
    private final ConcurrentHashMap<String, Window> windows = new ConcurrentHashMap<>();

    public RateLimitFilter(Clock clock, ObjectMapper objectMapper) {
        this.clock = clock;
        this.objectMapper = objectMapper;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        String path = request.getServletPath();
        Integer limit = LIMITS.get(path);
        if (limit == null || !"POST".equalsIgnoreCase(request.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        long now = clock.millis();
        String key = path + "|" + request.getRemoteAddr();
        Window window = windows.compute(key,
                (k, old) -> (old == null || now - old.start >= WINDOW_MILLIS) ? new Window(now) : old);
        int count = window.count.incrementAndGet();

        if (windows.size() > 10_000) {
            windows.entrySet().removeIf(e -> now - e.getValue().start >= WINDOW_MILLIS);
        }

        if (count > limit) {
            response.setStatus(429);
            response.setHeader("Retry-After", "60");
            response.setContentType("application/json");
            objectMapper.writeValue(response.getOutputStream(),
                    new ApiErrorResponse("Too many attempts. Please wait a minute and try again.",
                            ErrorCode.RATE_LIMITED.name(), Map.of()));
            return;
        }
        chain.doFilter(request, response);
    }

    private static final class Window {
        final long start;
        final AtomicInteger count = new AtomicInteger();

        Window(long start) {
            this.start = start;
        }
    }
}
