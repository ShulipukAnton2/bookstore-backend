package ua.viti.pz26.course;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 160)
    private String title;
    @Column(nullable = false, length = 100)
    private String instructor;
    protected Course() { }
    public Course(String title, String instructor) { this.title = title; this.instructor = instructor; }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getInstructor() { return instructor; }
}
