package ryanserra.price_tracker_jobs.infrastructure;

import com.price.tracker.core.entity.dto.ScrapedProduct;

import java.util.List;

public interface ProductScraper {
    List<ScrapedProduct> scraped(String url);
}
