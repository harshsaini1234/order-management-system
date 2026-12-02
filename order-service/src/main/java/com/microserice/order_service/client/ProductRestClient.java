package com.microserice.order_service.client;

import com.microserice.order_service.dto.Response.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class ProductRestClient {
    private final RestClient productRestClient;



    public ProductResponse getProductById(Long productId){
        return productRestClient
                .get()
                .uri("/api/products/{id}",productId)
                .retrieve()
                .body(ProductResponse.class);

    }
}

