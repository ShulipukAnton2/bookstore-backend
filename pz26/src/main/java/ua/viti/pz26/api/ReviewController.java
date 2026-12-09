package ua.viti.pz26.api;

import ua.viti.pz26.review.CourseReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private final CourseReviewService reviews;
    public ReviewController(CourseReviewService reviews) { this.reviews = reviews; }
    @DeleteMapping("/{reviewId}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String reviewId) { reviews.delete(reviewId); }
}
