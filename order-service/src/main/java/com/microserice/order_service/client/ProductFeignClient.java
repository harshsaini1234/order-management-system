package com.microserice.order_service.client;

import com.microserice.order_service.dto.Response.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient( name = "product-services") // I am confuse but I think product-services is not correct
public interface  ProductFeignClient {
    @GetMapping("/api/products/{id}")
    ProductResponse getProductById(@PathVariable("id") long productId);
}
