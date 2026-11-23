package kz.kbtu.practice6.controller;

import kz.kbtu.practice6.service.ExternalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class QuoteController {

    private final ExternalService externalService;

    public QuoteController(ExternalService externalService) {
        this.externalService = externalService;
    }

    @GetMapping("/quote")
    public String getQuote() {
        return externalService.getQuote();
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Practice 6";
    }
}
