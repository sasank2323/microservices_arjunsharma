package com.apigateway.Gateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

//this is for local filter
@Component
@Slf4j
public class LoggingOrderFilter extends AbstractGatewayFilterFactory<LoggingOrderFilter.Config> {

    public LoggingOrderFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {

        return (exchange, chain) -> {
            // Log the incoming request
            ServerHttpRequest request = exchange.getRequest();
            log.info("Incoming request: {} {}", request.getMethod(), request.getURI());

            // Proceed with the filter chain
            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                // Log the outgoing response
                ServerHttpResponse response = exchange.getResponse();
                log.info("Outgoing response: {}", response.getStatusCode());
            }));
        };
    }

    public static class Config {
        // Configuration properties for the filter
    }
}
