package com.microservice_1.microservice_1project.service;

import com.microservice_1.microservice_1project.Entity.product;
import com.microservice_1.microservice_1project.dto.productDto;
import com.microservice_1.microservice_1project.repository.productrepo;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;

@Service
@Slf4j
@RequiredArgsConstructor
public class productService {
    private final ModelMapper modelMapper;
    private final productrepo productrepo;

    @RateLimiter(name = "productRateLimiter")
//    @CircuitBreaker(name = "productCircuitBreaker", fallbackMethod = "getAllInventoryFallback")
//    @Retry(name = "productRetry")
    public List<productDto> getallinventory() {
        log.info("Fetching all products from the inventory");
        List<productDto> products = productrepo.findAll().stream()
                .map(product -> modelMapper.map(product, productDto.class))
                .toList();
        return products;
    }

    @RateLimiter(name = "productRateLimiter")
    @CircuitBreaker(name = "productCircuitBreaker", fallbackMethod = "getProductByIdFallback")
    @Retry(name = "productRetry")
    public ResponseEntity<productDto> getproductbyid(Long product_id) {
        log.info("Fetching product with ID: {}", product_id);
        return productrepo.findById(product_id)
                .map(product -> ResponseEntity.ok(modelMapper.map(product, productDto.class)))
                .orElse(ResponseEntity.notFound().build());
    }

    @RateLimiter(name = "productRateLimiter")
    @CircuitBreaker(name = "productCircuitBreaker", fallbackMethod = "addProductFallback")
    public productDto addProduct(productDto dto) {
        log.info("Saving product: {}", dto.getTitle());
        product entity = modelMapper.map(dto, product.class);
        entity.setId(null);
        product saved = productrepo.save(entity);
        return modelMapper.map(saved, productDto.class);
    }

    @RateLimiter(name = "productBulkRateLimiter")
    @CircuitBreaker(name = "productCircuitBreaker", fallbackMethod = "addProductsFallback")
    public List<productDto> addProducts(List<productDto> dtos) {
        log.info("Saving {} products", dtos.size());
        List<product> entities = dtos.stream()
                .map(dto -> {
                    product entity = modelMapper.map(dto, product.class);
                    entity.setId(null);
                    return entity;
                })
                .toList();
        return productrepo.saveAll(entities).stream()
                .map(saved -> modelMapper.map(saved, productDto.class))
                .toList();
    }

    // ---- Fallbacks ----
    // Attached to @CircuitBreaker (NOT @Retry) so failures are still counted
    // by the circuit breaker before falling back. RateLimiter (429) stays outermost.

    public List<productDto> getAllInventoryFallback(Throwable ex) {
        log.warn("Fallback triggered for getallinventory: {}", ex.getMessage());
        return Collections.emptyList();
    }

    public ResponseEntity<productDto> getProductByIdFallback(Long product_id, Throwable ex) {
        log.warn("Fallback triggered for getproductbyid({}): {}", product_id, ex.getMessage());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }

    public productDto addProductFallback(productDto dto, Throwable ex) {
        log.warn("Fallback triggered for addProduct({}): {}", dto != null ? dto.getTitle() : null, ex.getMessage());
        if (isResilienceFailure(ex)) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Product service is temporarily unavailable. Product was not saved.", ex);
        }
        throwUnchecked(ex);
        return null;
    }

    public List<productDto> addProductsFallback(List<productDto> dtos, Throwable ex) {
        log.warn("Fallback triggered for addProducts(count={}): {}", dtos != null ? dtos.size() : 0, ex.getMessage());
        if (isResilienceFailure(ex)) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Product service is temporarily unavailable. Products were not saved.", ex);
        }
        throwUnchecked(ex);
        return Collections.emptyList();
    }

    private boolean isResilienceFailure(Throwable ex) {
        return ex instanceof CallNotPermittedException
                || ex instanceof DataAccessException
                || ex instanceof IOException
                || ex instanceof TimeoutException;
    }

    private void throwUnchecked(Throwable ex) {
        if (ex instanceof RuntimeException runtimeException) {
            throw runtimeException;
        }
        if (ex instanceof Error error) {
            throw error;
        }
        throw new RuntimeException(ex);
    }
}
