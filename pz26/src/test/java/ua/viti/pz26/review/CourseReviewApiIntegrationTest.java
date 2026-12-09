package ua.viti.pz26.review;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ua.viti.pz26.course.CourseRepository;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@TestMethodOrder(MethodOrderer.Random.class)
class CourseReviewApiIntegrationTest {
    @Container static final MongoDBContainer mongo = new MongoDBContainer("mongo:7");
    @Container static final PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("pz26_test").withUsername("test").withPassword("test");

    @DynamicPropertySource
    static void databaseProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.mongodb.uri", mongo::getReplicaSetUrl);
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired TestRestTemplate http;
    @Autowired CourseReviewRepository reviewRepository;
    @Autowired CourseRepository courseRepository;
    @LocalServerPort int port;

    @BeforeEach void cleanDatabases() {
        reviewRepository.deleteAll();
        courseRepository.deleteAll();
    }

    @Test void addAndListReviews_roundTrip() throws InterruptedException {
        long courseId = createCourse();
        postReview(courseId, "Олена", "Добре пояснено", 5);
        Thread.sleep(20); // Mongo зберігає дати з точністю до мілісекунди.
        postReview(courseId, "Іван", "Корисний курс", 4);

        ResponseEntity<JsonNode> response = http.getForEntity(url("/api/courses/" + courseId + "/reviews"), JsonNode.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(2);
        assertThat(response.getBody().get(0).get("author").asText()).isEqualTo("Іван");
        assertThat(response.getBody().get(0).get("id").asText()).isNotBlank();
    }

    @Test void addReview_toMissingCourseReturns404AndStoresNothing() {
        ResponseEntity<String> response = http.postForEntity(url("/api/courses/999999/reviews"),
                Map.of("author", "Олена", "text", "Відгук", "rating", 5), String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(reviewRepository.count()).isZero();
    }

    @Test void blankReviewTextReturns400() {
        long courseId = createCourse();
        ResponseEntity<String> response = http.postForEntity(url("/api/courses/" + courseId + "/reviews"),
                Map.of("author", "Олена", "text", "  ", "rating", 5), String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(reviewRepository.count()).isZero();
    }

    private long createCourse() {
        JsonNode body = http.postForObject(url("/api/courses"), Map.of("title", "Java", "instructor", "Викладач"), JsonNode.class);
        return body.get("id").asLong();
    }
    private void postReview(long courseId, String author, String text, int rating) {
        ResponseEntity<String> response = http.postForEntity(url("/api/courses/" + courseId + "/reviews"),
                Map.of("author", author, "text", text, "rating", rating), String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    }
    private String url(String path) { return "http://localhost:" + port + path; }
}
