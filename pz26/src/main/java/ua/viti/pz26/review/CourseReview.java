package ua.viti.pz26.review;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document("course_reviews")
public class CourseReview {
    @Id private String id;
    private Long courseId; // Звичайне посилання на PostgreSQL, не зовнішній ключ.
    private String author;
    private String text;
    private int rating;
    private Instant createdAt;
    protected CourseReview() { }
    public CourseReview(Long courseId, String author, String text, int rating, Instant createdAt) {
        this.courseId = courseId; this.author = author; this.text = text; this.rating = rating; this.createdAt = createdAt;
    }
    public String getId() { return id; }
    public Long getCourseId() { return courseId; }
    public String getAuthor() { return author; }
    public String getText() { return text; }
    public int getRating() { return rating; }
    public Instant getCreatedAt() { return createdAt; }
}
