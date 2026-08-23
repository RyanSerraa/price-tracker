package com.price.tracker.core.service;

import com.price.tracker.core.repository.MarketProductRepository;
import org.springframework.stereotype.Service;

@Service
public class MarketProductService {

   private final MarketProductRepository marketProductRepository;

    public MarketProductService(MarketProductRepository marketProductRepository) {
        this.marketProductRepository = marketProductRepository;
    }


}
