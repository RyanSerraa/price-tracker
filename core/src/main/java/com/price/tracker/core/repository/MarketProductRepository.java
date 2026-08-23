package com.price.tracker.core.repository;

import com.price.tracker.core.entity.MarketProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarketProductRepository extends JpaRepository<MarketProduct, Long> {
}
