package com.library.proj.Service;

import com.library.proj.Entity.Book;
import com.library.proj.Repositry.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public Book addBook(Book book) {

        // Trim and duplicate check can stay as you had
        String title = book.getTitle().trim();
        book.setTitle(title);

        if (book.getAvailableCopies() == null) {
            // keep in sync: if available copies missing, use total copies
            book.setAvailableCopies(book.getTotalCopies());
        }

        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    // ⭐ THIS ONE IS CRITICAL
    @Override
    public Book updateCopies(Integer id, Integer copies) {
        Book book = bookRepository.findById(id).orElseThrow();

        // update TOTAL copies
        book.setTotalCopies(copies);

        // if we reduced total below available, clamp available
        if (book.getAvailableCopies() > copies) {
            book.setAvailableCopies(copies);
        }

        return bookRepository.save(book);
    }

    @Override
    public Book findById(Integer id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }
}
