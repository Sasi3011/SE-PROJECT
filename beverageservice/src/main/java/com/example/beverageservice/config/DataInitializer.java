package com.example.beverageservice.config;
import com.example.beverageservice.beverage.model.Beverage;
import com.example.beverageservice.beverage.repo.BeverageRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(BeverageRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Beverage("Espresso", "COFFEE", new BigDecimal("2.50"), true));
                repo.save(new Beverage("Cappuccino", "COFFEE", new BigDecimal("3.00"), true));
                repo.save(new Beverage("Masala Tea", "TEA", new BigDecimal("1.75"), true));
                repo.save(new Beverage("Hot Milk", "MILK", new BigDecimal("1.25"), true));
            }
        };
    }
}