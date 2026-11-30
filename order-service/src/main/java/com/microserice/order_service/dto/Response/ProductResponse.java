package com.microserice.order_service.dto.Response;

import java.math.BigDecimal;

public record ProductResponse(

        Long id,
        String name,
        String sku,
        String description,
        BigDecimal price,
        Integer stockQuantity
) {
}
