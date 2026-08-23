package com.price.tracker.core.service;

import com.price.tracker.core.repository.MarketRepository;
import org.springframework.stereotype.Service;

@Service
public class MarketService {

    private final MarketRepository marketRepository;

    public MarketService(MarketRepository marketRepository) {
        this.marketRepository = marketRepository;
    }
}
