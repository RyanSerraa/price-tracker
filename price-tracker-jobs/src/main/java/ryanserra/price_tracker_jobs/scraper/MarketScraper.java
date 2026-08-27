package ryanserra.price_tracker_jobs.scraper;

import com.price.tracker.core.entity.dto.ScrapedProduct;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import ryanserra.price_tracker_jobs.infrastructure.ProductScraper;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class MarketScraper implements ProductScraper {
    private static final String URL = "https://www.redeconomia.com.br/encartes/";

    // Identifica se a linha contém indícios de preço para mandar à LLM
    private static final Pattern PRICE_PATTERN = Pattern.compile("\\b\\d{1,3}[,\\.]\\d{2}\\b");

    private final ProductExtractor extractor;

    public MarketScraper() {
        // Conecta ao Ollama rodando localmente na porta padrão 11434
        OllamaChatModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2") // Ou "mistral", "qwen2.5:coder"
                .temperature(0.0)
                .timeout(Duration.ofSeconds(600))
                .build();

        this.extractor = AiServices.create(ProductExtractor.class, model);
    }

    @Override
    public List<ScrapedProduct> scraped(String url) {
        try {
            Document document = Jsoup.connect(URL)
                    .userAgent("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36")
                    .get();

            Element pdfLink = document.select("a[href$=.pdf]").first();

            if (pdfLink == null) {
                throw new IllegalStateException("PDF do encarte não encontrado");
            }

            String pdfUrl = pdfLink.absUrl("href");
            System.out.println("PDF encontrado: " + pdfUrl);

            return parsePdfProducts(pdfUrl);

        } catch (IOException e) {
            throw new RuntimeException("Erro ao realizar scraping", e);
        }
    }

    private List<ScrapedProduct> parsePdfProducts(String pdfUrl) throws IOException {
        byte[] pdfBytes = Jsoup.connect(pdfUrl)
                .ignoreContentType(true)
                .maxBodySize(0)
                .execute()
                .bodyAsBytes();

        StringBuilder batchText = new StringBuilder();

        try (PDDocument pdfDocument = Loader.loadPDF(pdfBytes)) {
            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setSortByPosition(true);

            String pdfText = stripper.getText(pdfDocument);
            String[] lines = pdfText.split("\\r?\\n");

            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("OFERTAS VÁLIDAS") || line.contains("www.redeconomia")) {
                    continue;
                }
                // Concatena apenas linhas com números de preços
                if (PRICE_PATTERN.matcher(line).find()) {
                    batchText.append(line).append("\n");
                }
            }
        }

        System.out.println("Enviando bloco de texto para o Ollama...");

        // Uma única requisição para todo o lote
        return extractor.extractProductsBatch(batchText.toString()).products();
    }
}