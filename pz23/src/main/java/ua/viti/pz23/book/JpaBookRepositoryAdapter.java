package ua.viti.pz23.book;

import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class JpaBookRepositoryAdapter implements BookRepository {
    private final BookJpaRepository jpa;
    public JpaBookRepositoryAdapter(BookJpaRepository jpa) { this.jpa = jpa; }
    @Override public List<Book> findAll() { return jpa.findAll(); }
    @Override public Optional<Book> findById(Long id) { return jpa.findById(id); }
    @Override public Book save(Book book) { return jpa.save(book); }
    @Override public void delete(Book book) { jpa.delete(book); }
    @Override public void deleteAll() { jpa.deleteAll(); }
    @Override public Page<Book> findAll(Pageable pageable) { return jpa.findAll(pageable); }
    @Override public Page<Book> findByAuthorContainingIgnoreCase(String author, Pageable pageable) {
        return jpa.findByAuthorContainingIgnoreCase(author, pageable);
    }
}
