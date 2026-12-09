package ua.viti.pz26.review;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CourseReviewRepository extends MongoRepository<CourseReview, String> {
    List<CourseReview> findByCourseIdOrderByCreatedAtDesc(Long courseId);
}
