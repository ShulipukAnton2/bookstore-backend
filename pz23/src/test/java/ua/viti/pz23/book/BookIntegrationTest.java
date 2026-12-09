package ua.viti.pz23.book;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import ua.viti.pz23.PostgresIntegrationTest;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BookIntegrationTest extends PostgresIntegrationTest {
    @Autowired BookRepository repository;
    @Autowired BookService service;

    @BeforeEach
    void cleanDatabase() { repository.deleteAll(); }

    @Test
    void paginationReturnsRequestedPageAndTotal() {
        for (int i = 1; i <= 25; i++) {
            repository.save(new Book("Book " + i, "Author " + (i % 3), BigDecimal.valueOf(100 + i)));
        }
        var result = service.page(null, PageRequest.of(1, 10, Sort.by("title")));
        assertThat(result.content()).hasSize(10);
        assertThat(result.page()).isEqualTo(1);
        assertThat(result.totalElements()).isEqualTo(25);
        assertThat(result.totalPages()).isEqualTo(3);
    }

    @Test
    void authorFilterIsCaseInsensitiveAndDatabaseViewAndFunctionWork() {
        repository.save(new Book("Low", "Taras", new BigDecimal("150.00")));
        repository.save(new Book("High", "Taras", new BigDecimal("250.00")));
        repository.save(new Book("Other", "Olena", new BigDecimal("120.00")));
        assertThat(service.page("taras", PageRequest.of(0, 10)).totalElements()).isEqualTo(2);
        assertThat(service.discounted()).extracting("title").containsExactlyInAnyOrder("Low", "Other");
        assertThat(service.countByAuthor("TARAS")).isEqualTo(2);
    }
}
