package kz.kbtu.practice5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Practice5Application {

    public static void main(String[] args) {
        SpringApplication.run(Practice5Application.class, args);
    }
}
