package ua.viti.catalog.equipment;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class EquipmentRepositoryDataJpaTest {
    @Container
    @ServiceConnection
    static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired EquipmentRepository repository;

    @DynamicPropertySource
    static void databaseProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.liquibase.change-log", () -> "classpath:db/changelog/db.changelog-master.yaml");
    }

    @Test
    void pageReturnsRequestedPageAndTotalCount() {
        repository.saveAll(List.of(
                item("Тестовий прилад А", "Перший опис", "Тест", "10.00"),
                item("Тестовий прилад Б", "Другий опис", "Тест", "20.00"),
                item("Тестовий прилад В", "Третій опис", "Тест", "30.00")));
        repository.flush();

        Page<Equipment> first = repository.findByCategoryIgnoreCase("Тест", PageRequest.of(0, 2));
        Page<Equipment> second = repository.findByCategoryIgnoreCase("Тест", PageRequest.of(1, 2));

        assertThat(first.getContent()).hasSize(2);
        assertThat(first.getTotalElements()).isEqualTo(3);
        assertThat(second.getContent()).hasSize(1);
        assertThat(second.getTotalPages()).isEqualTo(2);
    }

    @Test
    void fullTextFindsWholeWordAndRequiresAllQueryWords() {
        Equipment exact = repository.save(item("Радіомодуль", "Цифровий сигнал для навчальної мережі", "Тест", "10.00"));
        repository.save(item("Радіо", "Навчальна мережа для практики", "Тест", "20.00"));
        repository.save(item("Мережевий модуль", "Аналоговий пристрій для лабораторії", "Тест", "30.00"));
        repository.flush();

        List<Equipment> results = repository.searchFullText("навчальна мережа");

        assertThat(results).extracting(Equipment::getId).contains(exact.getId());
        assertThat(results).hasSize(2);
        assertThat(repository.searchFullText("радіо")).extracting(Equipment::getName).containsExactly("Радіо");
    }

    @Test
    void fullTextRanksNameAheadOfDescription() {
        Equipment nameMatch = repository.save(item("Сигнальний генератор", "Лабораторний пристрій", "Тест", "10.00"));
        repository.save(item("Пристрій лабораторний", "Сигнальний генератор для занять", "Тест", "20.00"));
        repository.flush();

        assertThat(repository.searchFullText("сигнальний генератор").getFirst().getId()).isEqualTo(nameMatch.getId());
    }

    private Equipment item(String name, String description, String category, String price) {
        return new Equipment(name, description, category, new BigDecimal(price));
    }
}
