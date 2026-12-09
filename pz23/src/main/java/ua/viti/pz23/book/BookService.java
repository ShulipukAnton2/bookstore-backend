package ua.viti.pz23.book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import static ua.viti.pz23.book.BookDtos.*;

@Service
@Transactional
public class BookService {
    private final BookRepository repository;
    private final JdbcTemplate jdbc;
    public BookService(BookRepository repository, JdbcTemplate jdbc) { this.repository = repository; this.jdbc = jdbc; }
    public List<BookCard> findAll() { return repository.findAll().stream().map(BookCard::from).toList(); }
    public BookCard get(long id) { return BookCard.from(require(id)); }
    public BookCard create(BookRequest request) { return BookCard.from(repository.save(new Book(request.title(), request.author(), request.price()))); }
    public BookCard update(long id, BookRequest request) {
        Book book = require(id); book.update(request.title(), request.author(), request.price());
        return BookCard.from(repository.save(book));
    }
    public void delete(long id) { repository.delete(require(id)); }
    @Transactional(readOnly = true)
    public PageDto<BookCard> page(String author, Pageable pageable) {
        Page<Book> result = author == null || author.isBlank()
                ? repository.findAll(pageable)
                : repository.findByAuthorContainingIgnoreCase(author, pageable);
        return new PageDto<>(result.map(BookCard::from).getContent(), result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages());
    }
    @Transactional(readOnly = true)
    public List<BookCard> discounted() {
        return jdbc.query("select id, title, author, price from books_discounted order by id",
                (rs, row) -> new BookCard(rs.getLong("id"), rs.getString("title"), rs.getString("author"), rs.getBigDecimal("price")));
    }
    @Transactional(readOnly = true)
    public long countByAuthor(String author) {
        Long result = jdbc.queryForObject("select count_books_by_author(?)", Long.class, author);
        return result == null ? 0 : result;
    }
    private Book require(long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }
}
