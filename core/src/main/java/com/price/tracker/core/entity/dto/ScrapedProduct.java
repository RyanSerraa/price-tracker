package com.price.tracker.core.entity.dto;

import java.math.BigDecimal;

public record ScrapedProduct(
        String name,
        String brand,
        String weight,
        BigDecimal price
) {
}
