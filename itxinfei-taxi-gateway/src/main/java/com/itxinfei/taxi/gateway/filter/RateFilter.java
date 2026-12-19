package com.itxinfei.taxi.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 网关限流：默认每秒 5 个令牌，超出返回 429。
 * 原 Zuul RateFilter 的等价实现（Guava RateLimiter 为阻塞式，这里改为滑动秒窗口计数）。
 */
@Component
public class RateFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(RateFilter.class);

    private static final int PERMIT_PER_SECOND = 5;

    private final AtomicInteger counter = new AtomicInteger();
    private volatile long windowStart = System.currentTimeMillis();

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long now = System.currentTimeMillis();
        if (now - windowStart >= 1000L) {
            synchronized (this) {
                if (now - windowStart >= 1000L) {
                    windowStart = now;
                    counter.set(0);
                }
            }
        }

        if (counter.incrementAndGet() <= PERMIT_PER_SECOND) {
            return chain.filter(exchange);
        }

        log.warn("rate limited, path={}", exchange.getRequest().getURI().getPath());
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
        response.getHeaders().setContentType(new MediaType(MediaType.TEXT_PLAIN, StandardCharsets.UTF_8));
        DataBuffer buffer = response.bufferFactory().wrap("请求过于频繁".getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return 2;
    }
}