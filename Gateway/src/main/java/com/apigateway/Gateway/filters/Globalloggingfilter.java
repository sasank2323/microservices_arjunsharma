package com.apigateway.Gateway.filters;


import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class Globalloggingfilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Log the incoming request
        ServerHttpRequest request = exchange.getRequest();
        log.info("Incoming request: {} {}", request.getMethod(), request.getURI());

        // Proceed with the filter chain
        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            // Log the outgoing response
            ServerHttpResponse response = exchange.getResponse();
            log.info("Outgoing response: {}", response.getStatusCode());
        }));
    }
     // to set the filter order, lower values have higher priority. You can adjust this value based on your requirements.
    @Override
    public int getOrder() {
        return -1; // Set the order of the filter (lower values have higher priority)
    }
}
