package ua.edu.viti.gz12;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import ua.edu.viti.gz12.domain.Book;
import ua.edu.viti.gz12.repository.BookJpaRepository;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class BookPostgresIntegrationTest {
    @Autowired BookJpaRepository books;

    @Test
    void savesAndReadsBookFromPostgres() {
        Book saved = books.save(new Book(null, "Тестова книга", "Автор", new BigDecimal("123.45"), 2025,
                "Тест", "/cover.jpg", "Перевірка PostgreSQL"));

        Book loaded = books.findById(saved.getId()).orElseThrow();
        assertThat(loaded.getTitle()).isEqualTo("Тестова книга");
        assertThat(loaded.getPrice()).isEqualByComparingTo("123.45");
        assertThat(books.findByGenreIgnoreCase("тест")).extracting(Book::getId).contains(saved.getId());
    }
}
