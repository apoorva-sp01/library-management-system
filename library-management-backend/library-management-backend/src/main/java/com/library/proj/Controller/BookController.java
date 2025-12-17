package com.library.proj.Controller;

import com.library.proj.Entity.Book;
import com.library.proj.Repositry.BookRepository;
import com.library.proj.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Autowired
    private BookService bookService;

    // User + admin: view all book098
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.findAll();
    }

    // ⭐ Admin: add a book (genre included in Book object)
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        // Book object contains title, author, isbn, totalCopies, availableCopies, finePerDay, genre
        return bookService.addBook(book);
    }

    // Admin: delete a book
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
    }

    // ⭐ Admin: update number of copies (genre untouched)
    @PutMapping("/{id}/copies")
    public Book updateCopies(@PathVariable Integer id, @RequestBody Map<String, Integer> body) {

        Integer newCopies = body.get("totalCopies");

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        book.setTotalCopies(newCopies);
        book.setAvailableCopies(newCopies);

        return bookRepository.save(book);
    }
}
