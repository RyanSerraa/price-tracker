package com.price.tracker.core.service;

import com.price.tracker.core.repository.PriceHistoryRepository;
import org.springframework.stereotype.Service;

@Service
public class PriceHistoryService {

   private final  PriceHistoryRepository priceHistoryRepository;

    public PriceHistoryService(PriceHistoryRepository priceHistoryRepository) {
        this.priceHistoryRepository = priceHistoryRepository;
    }
}
