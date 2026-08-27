package ryanserra.price_tracker_jobs.scraper;

import com.price.tracker.core.entity.dto.ScrapedProduct;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

import java.util.List;

public interface ProductExtractor {

    // Record Wrapper para o LangChain4j conseguir montar o Schema JSON do Ollama
    record ProductList(List<ScrapedProduct> products) {}

    @UserMessage("""
        Você é um assistente especialista em extração de dados de encartes de supermercado.
        
        Analise o bloco de texto abaixo e reconstrua a lista de TODOS os produtos encontrados.
        
        Regras para cada item da lista:
        - name: Nome do produto sem a marca e sem a unidade de peso (ex: "Lasanha", "Margarina").
        - brand: Nome da marca se presente no texto (ex: "PERDIGÃO", "SEARA", "SADIA"). Retorne null se não houver.
        - weight: Peso, medida ou quantidade (ex: "500g", "1kg", "672g", "1,5L"). Retorne null se não houver.
        - price: O valor numérico decimal do preço (ex: 15.98, 28.97). Ignore textos como "TV $" ou "cada".
        
        Separe produtos que tenham ficado na mesma linha por causa do layout do PDF.
        
        Texto do encarte:
        {{textBlock}}
        """)
    ProductList extractProductsBatch(@V("textBlock") String textBlock);
}