package ua.edu.viti.gz12.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import ua.edu.viti.gz12.domain.Book;
import ua.edu.viti.gz12.repository.BookJpaRepository;
import java.math.BigDecimal;

@Configuration
@Profile("!inmemory")
public class BookSeeder {
    @Bean
    ApplicationRunner seedBooks(BookJpaRepository books) {
        return args -> {
            if (books.count() == 0) {
                books.save(new Book(null, "Тигролови", "Іван Багряний", new BigDecimal("320.00"), 1944,
                        "Пригоди", "/covers/tigrolovy.jpg", "Пригодницький роман про свободу і гідність."));
                books.save(new Book(null, "Лісова пісня", "Леся Українка", new BigDecimal("250.00"), 1911,
                        "Драма", "/covers/lisova-pisnia.jpg", "Драма-феєрія про світ людини й природи."));
                books.save(new Book(null, "Кобзар", "Тарас Шевченко", new BigDecimal("400.00"), 1840,
                        "Поезія", "/covers/kobzar.jpg", "Збірка поетичних творів."));
            }
        };
    }
}
