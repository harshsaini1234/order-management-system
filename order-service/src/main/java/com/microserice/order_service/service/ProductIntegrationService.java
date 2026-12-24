package com.microserice.order_service.service;

import com.microserice.order_service.client.ProductFeignClient;
import com.microserice.order_service.dto.Response.ProductResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
@RequiredArgsConstructor
public class ProductIntegrationService {
    private final ProductFeignClient productFeignClient;

    @Qualifier("productServiceExecutor")
    private final Executor productServiceExecutor;

    @Retry(
            name = "productServices",
            fallbackMethod = "getProductByIdFallback"

    )
    @CircuitBreaker(name="productServices")
    @TimeLimiter(name = "productServices")
    public CompletableFuture<ProductResponse> getProductById(Long productId){
        return  CompletableFuture.supplyAsync(()->
                productFeignClient.getProductById(productId),productServiceExecutor);
    }

    private CompletableFuture<ProductResponse> getProductByIdFallback(Long productId,Throwable exception){
        System.out.println("Fallback executed for productID : "+productId);
        return CompletableFuture.failedFuture(new RuntimeException("Product Service is currently unavailable. Please try again later ", exception));


    }

//    public ProductResponse getProductByIdFallback(Long productId,Throwable exception){
//        throw new RuntimeException("Product Service is currently unavailable. Please try again later",exception);
//    }

}
