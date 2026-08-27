package ryanserra.price_tracker_jobs.scraper;

import com.price.tracker.core.entity.dto.ScrapedProduct;

import java.util.List;

class MarketScraperTest {

    public static void main(String[] args) {

        MarketScraper scraper = new MarketScraper();

        List<ScrapedProduct> products = scraper.scraped("teste");

        System.out.println("Produtos encontrados: " + products);
    }
}