package kz.kbtu.sis3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import kz.kbtu.sis3.client.ExchangeRateClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "Rates", description = "External exchange rate API")
@RestController
@RequestMapping("/api/rates")
public class RateController {

    private final ExchangeRateClient exchangeRateClient;

    public RateController(ExchangeRateClient exchangeRateClient) {
        this.exchangeRateClient = exchangeRateClient;
    }

    @Operation(summary = "Get USD to KZT rate (retry, circuit breaker, fallback)")
    @GetMapping("/usd-kzt")
    public Map<String, Object> usdToKzt() {
        return exchangeRateClient.getUsdToKzt();
    }
}
