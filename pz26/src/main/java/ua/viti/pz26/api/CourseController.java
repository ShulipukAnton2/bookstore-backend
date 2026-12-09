package ua.viti.pz26.api;

import ua.viti.pz26.course.*;
import ua.viti.pz26.review.CourseReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static ua.viti.pz26.api.ApiDtos.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseRepository courses;
    private final CourseReviewService reviews;
    public CourseController(CourseRepository courses, CourseReviewService reviews) { this.courses = courses; this.reviews = reviews; }
    @GetMapping public List<CourseResponse> list() { return courses.findAll().stream().map(c -> new CourseResponse(c.getId(), c.getTitle(), c.getInstructor())).toList(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@Valid @RequestBody CourseRequest req) {
        Course c = courses.save(new Course(req.title(), req.instructor())); return new CourseResponse(c.getId(), c.getTitle(), c.getInstructor());
    }
    @GetMapping("/{courseId}/reviews") public List<ReviewResponse> reviews(@PathVariable Long courseId) { return reviews.list(courseId); }
    @PostMapping("/{courseId}/reviews") @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse addReview(@PathVariable Long courseId, @Valid @RequestBody ReviewRequest req) { return reviews.add(courseId, req); }
}
