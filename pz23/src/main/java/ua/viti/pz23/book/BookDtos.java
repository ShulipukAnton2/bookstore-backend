package ua.viti.pz23.book;

import java.math.BigDecimal;
import java.util.List;

public final class BookDtos {
    private BookDtos() { }
    public record BookRequest(String title, String author, BigDecimal price) { }
    public record BookCard(Long id, String title, String author, BigDecimal price) {
        static BookCard from(Book b) { return new BookCard(b.getId(), b.getTitle(), b.getAuthor(), b.getPrice()); }
    }
    public record PageDto<T>(List<T> content, int page, int size, long totalElements, int totalPages) { }
}
