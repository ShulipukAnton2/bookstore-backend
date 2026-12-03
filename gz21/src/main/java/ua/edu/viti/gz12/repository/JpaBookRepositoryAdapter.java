package ua.edu.viti.gz12.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import ua.edu.viti.gz12.domain.Book;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
@Profile("!inmemory")
public class JpaBookRepositoryAdapter implements BookRepository {
    private final BookJpaRepository jpa;

    public JpaBookRepositoryAdapter(BookJpaRepository jpa) { this.jpa = jpa; }
    @Override public List<Book> findAll() { return jpa.findAll(); }
    @Override public List<Book> findByGenre(String genre) { return jpa.findByGenreIgnoreCase(genre); }
    @Override public Optional<Book> findById(Long id) { return jpa.findById(id); }
    @Override public Book save(Book book) { return jpa.save(book); }
    @Override public boolean deleteById(Long id) {
        if (!jpa.existsById(id)) return false;
        jpa.deleteById(id);
        return true;
    }
}
