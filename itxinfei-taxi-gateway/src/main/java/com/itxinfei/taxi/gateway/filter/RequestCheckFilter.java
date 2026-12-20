package com.itxinfei.taxi.gateway.filter;

import jakarta.annotation.PostConstruct;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

/**
 * 请求合法性校验：timestamp + token + sign 签名，超时 60 秒视为非法。
 * 原 Zuul RequestCheckFilter 的等价实现。
 */
@Component
public class RequestCheckFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(RequestCheckFilter.class);

    /**
     * 请求签名密钥，只从运行环境读取。
     * 取值顺序：环境变量 ITXINFEI_TAXI_SIGN_SECRET → 配置项 itxinfei.gateway.sign-secret。
     * 都没有时启动即失败，不静默降级。
     */
    @Value("${ITXINFEI_TAXI_SIGN_SECRET:${itxinfei.gateway.sign-secret:}}")
    private String secret;

    private static final long EXPIRE_MILLIS = 60 * 1000L;

    @PostConstruct
    void validateSecret() {
        if (!StringUtils.hasText(secret)) {
            throw new IllegalStateException(
                    "缺少网关请求签名密钥：请设置环境变量 ITXINFEI_TAXI_SIGN_SECRET，"
                            + "或配置项 itxinfei.gateway.sign-secret");
        }
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String timestampHeader = request.getHeaders().getFirst("timestamp");
        String token = request.getHeaders().getFirst("token");
        String sign = request.getHeaders().getFirst("sign");

        boolean passed = timestampHeader != null && token != null && sign != null;
        if (passed) {
            try {
                long timestamp = Long.parseLong(timestampHeader);
                long now = System.currentTimeMillis();
                if (now - timestamp >= EXPIRE_MILLIS) {
                    passed = false;
                } else {
                    String localSign = DigestUtils.sha1Hex(token + timestamp + secret);
                    passed = localSign.equalsIgnoreCase(sign.trim());
                }
            } catch (NumberFormatException e) {
                passed = false;
            }
        }

        if (passed) {
            return chain.filter(exchange);
        }

        log.warn("illegal request, path={}", request.getURI().getPath());
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.valueOf(444));
        response.getHeaders().setContentType(new MediaType(MediaType.TEXT_PLAIN, StandardCharsets.UTF_8));
        DataBuffer buffer = response.bufferFactory().wrap("非法请求".getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return 0;
    }
}