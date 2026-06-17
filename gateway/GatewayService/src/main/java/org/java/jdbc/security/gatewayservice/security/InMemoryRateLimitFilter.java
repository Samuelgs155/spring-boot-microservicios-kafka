package org.java.jdbc.security.gatewayservice.security;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class InMemoryRateLimitFilter implements GlobalFilter, Ordered {

    private static final int MAX_REQUESTS = 10;
    private static final long WINDOW_SECONDS = 60;

    private final Map<String, ClientRequestCounter> counters = new ConcurrentHashMap<>();

    @Override
    public Mono<Void> filter(
            org.springframework.web.server.ServerWebExchange exchange,
            org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {

        String clientIp = exchange.getRequest()
                .getRemoteAddress()
                .getAddress()
                .getHostAddress();

        ClientRequestCounter counter = counters.computeIfAbsent(
                clientIp,
                key -> new ClientRequestCounter()
        );

        long now = Instant.now().getEpochSecond();

        synchronized (counter) {
            if (now - counter.windowStart >= WINDOW_SECONDS) {
                counter.windowStart = now;
                counter.requests.set(0);
            }

            int currentRequests = counter.requests.incrementAndGet();

            if (currentRequests > MAX_REQUESTS) {
                exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
                return exchange.getResponse().setComplete();
            }
        }

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -1;
    }

    private static class ClientRequestCounter {
        private long windowStart = Instant.now().getEpochSecond();
        private final AtomicInteger requests = new AtomicInteger(0);
    }
}
