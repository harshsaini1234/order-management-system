package com.microserice.order_service.service;

import com.microserice.order_service.client.ProductFeignClient;
import com.microserice.order_service.dto.Response.ProductResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductIntegrationService {
    private final ProductFeignClient productFeignClient;

    @CircuitBreaker(
            name="productServices",
            fallbackMethod = "getProductByIdFallback"
    )
    public ProductResponse getProductById(Long productId){
        return productFeignClient.getProductById(productId);
    }

    public ProductResponse getProductByIdFallback(Long productId,Throwable exception){
        throw new RuntimeException("Product Service is currently unavailable. Please try again later",exception);
    }

}
