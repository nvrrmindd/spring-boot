package kz.kbtu.practice7.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/api/user/hello")
    public String userHello(Authentication auth) {
        return "Hello, " + auth.getName() + "! Any logged-in user can see this.";
    }

    @GetMapping("/api/admin/hello")
    public String adminHello(Authentication auth) {
        return "Hello, " + auth.getName() + "! Only ADMIN can see this.";
    }
}
