package com.portfolio.pos.config;

import com.portfolio.pos.model.Product;
import com.portfolio.pos.repo.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import java.math.BigDecimal;

@Configuration
@Profile("dev")
public class DataSeeder {
    @Bean
    CommandLineRunner seed(ProductRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            repo.save(new Product("Espresso", "Drinks", new BigDecimal("2.40")));
            repo.save(new Product("Cappuccino", "Drinks", new BigDecimal("3.20")));
            repo.save(new Product("Croissant", "Bakery", new BigDecimal("1.90")));
            repo.save(new Product("Sandwich", "Food", new BigDecimal("4.50")));
            repo.save(new Product("Orange Juice", "Drinks", new BigDecimal("2.80")));
            repo.save(new Product("Muffin", "Bakery", new BigDecimal("2.10")));
            repo.save(new Product("Salad Bowl", "Food", new BigDecimal("6.90")));
            repo.save(new Product("Water 0.5L", "Drinks", new BigDecimal("1.20")));
        };
    }
}
