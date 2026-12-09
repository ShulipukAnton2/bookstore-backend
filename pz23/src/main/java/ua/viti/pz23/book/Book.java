package ua.viti.pz23.book;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 200)
    private String title;
    @Column(nullable = false, length = 160)
    private String author;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    protected Book() { }
    public Book(String title, String author, BigDecimal price) {
        this.title = title; this.author = author; this.price = price;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public BigDecimal getPrice() { return price; }
    public void update(String title, String author, BigDecimal price) {
        this.title = title; this.author = author; this.price = price;
    }
}
