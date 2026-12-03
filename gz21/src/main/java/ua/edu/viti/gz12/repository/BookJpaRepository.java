package ua.edu.viti.gz12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.viti.gz12.domain.Book;
import java.util.List;

public interface BookJpaRepository extends JpaRepository<Book, Long> {
    List<Book> findByGenreIgnoreCase(String genre);
}
