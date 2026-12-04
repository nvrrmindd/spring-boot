package kz.kbtu.sis3.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class ExchangeRateClient {

    private final Logger log = LoggerFactory.getLogger(ExchangeRateClient.class);
    private final RestTemplate restTemplate;
    private final String url;

    public ExchangeRateClient(RestTemplate restTemplate, @Value("${rate-api.url}") String url) {
        this.restTemplate = restTemplate;
        this.url = url;
    }

    @Retry(name = "rateApi", fallbackMethod = "fallback")
    @CircuitBreaker(name = "rateApi")
    public Map<String, Object> getUsdToKzt() {
        log.info("Calling external rate API");
        Map<?, ?> response = restTemplate.getForObject(url, Map.class);
        Map<?, ?> rates = (Map<?, ?>) response.get("rates");
        return Map.of("rate", rates.get("KZT"), "source", "external API");
    }

    public Map<String, Object> fallback(Exception e) {
        log.warn("Rate API failed, fallback used: {}", e.getMessage());
        return Map.of("rate", 500.0, "source", "fallback");
    }
}
