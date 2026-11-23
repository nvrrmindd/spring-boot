package kz.kbtu.bookshelf;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository repository;
    public BookController(BookRepository repository) {
        this.repository = repository;
    }
    @GetMapping
    public Page<Book> getAll(@PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return repository.findAll(pageable);
    }
    @GetMapping("/search")
    public Page<Book> searchByAuthor(@RequestParam String author,
                                     @PageableDefault(size = 5) Pageable pageable) {
        return repository.findByAuthorContainingIgnoreCase(author, pageable);
    }
}
