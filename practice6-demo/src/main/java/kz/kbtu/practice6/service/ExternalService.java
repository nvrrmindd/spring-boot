package kz.kbtu.practice6.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalService {

    private final RestTemplate restTemplate;

    @Value("${external.url}")
    private String url;

    public ExternalService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getQuote() {
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (RestClientException e) {
            return fallback();
        }
    }

    private String fallback() {
        return "External service is unavailable. This is a fallback response.";
    }
}
