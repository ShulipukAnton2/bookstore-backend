package ua.viti.pz23.book;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import static ua.viti.pz23.book.BookDtos.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;
    public BookController(BookService service) { this.service = service; }
    @GetMapping public List<BookCard> all() { return service.findAll(); }
    @GetMapping("/page") public PageDto<BookCard> page(@RequestParam(required = false) String author,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) { return service.page(author, pageable); }
    @GetMapping("/{id}") public BookCard get(@PathVariable long id) { return service.get(id); }
    @GetMapping("/discounted") public List<BookCard> discounted() { return service.discounted(); }
    @GetMapping("/count-by-author") public long countByAuthor(@RequestParam String author) { return service.countByAuthor(author); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public BookCard create(@RequestBody BookRequest request) { return service.create(request); }
    @PutMapping("/{id}") public BookCard update(@PathVariable long id, @RequestBody BookRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id) { service.delete(id); }
}
