package ua.viti.pz26.api;

import jakarta.validation.constraints.*;
import java.time.Instant;

public final class ApiDtos {
    private ApiDtos() { }
    public record CourseRequest(@NotBlank @Size(max = 160) String title, @NotBlank @Size(max = 100) String instructor) { }
    public record CourseResponse(Long id, String title, String instructor) { }
    public record ReviewRequest(@NotBlank @Size(max = 100) String author, @NotBlank @Size(max = 2000) String text, @Min(1) @Max(5) int rating) { }
    public record ReviewResponse(String id, Long courseId, String author, String text, int rating, Instant createdAt) { }
    public record ErrorResponse(int status, String error) { }
}
