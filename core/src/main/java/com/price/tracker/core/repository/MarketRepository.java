package com.price.tracker.core.repository;

import com.price.tracker.core.entity.Market;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarketRepository extends JpaRepository<Market, Long> {
}
