package ua.viti.pz26.review;

import ua.viti.pz26.api.ApiDtos.*;
import ua.viti.pz26.course.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.List;

@Service
public class CourseReviewService {
    private final CourseReviewRepository reviews;
    private final CourseRepository courses;
    public CourseReviewService(CourseReviewRepository reviews, CourseRepository courses) { this.reviews = reviews; this.courses = courses; }
    public List<ReviewResponse> list(Long courseId) {
        if (!courses.existsById(courseId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Курс не знайдено");
        return reviews.findByCourseIdOrderByCreatedAtDesc(courseId).stream().map(this::toDto).toList();
    }
    public ReviewResponse add(Long courseId, ReviewRequest req) {
        if (!courses.existsById(courseId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Курс не знайдено");
        return toDto(reviews.save(new CourseReview(courseId, req.author(), req.text(), req.rating(), Instant.now())));
    }
    public void delete(String reviewId) {
        if (!reviews.existsById(reviewId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Відгук не знайдено");
        reviews.deleteById(reviewId);
    }
    private ReviewResponse toDto(CourseReview r) { return new ReviewResponse(r.getId(), r.getCourseId(), r.getAuthor(), r.getText(), r.getRating(), r.getCreatedAt()); }
}
