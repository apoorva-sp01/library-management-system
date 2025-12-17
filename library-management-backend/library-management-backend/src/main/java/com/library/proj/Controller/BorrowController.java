package com.library.proj.Controller;

import com.library.proj.Entity.Book;
import com.library.proj.Entity.BorrowRecord;
import com.library.proj.Entity.User;
import com.library.proj.Error.ExceptionFound;
import com.library.proj.Repositry.BookRepository;
import com.library.proj.Repositry.BorrowRecordRepository;
import com.library.proj.Repositry.UserRepository;
import com.library.proj.Service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/borrow")
@CrossOrigin(origins = "http://localhost:4200")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @Autowired
    
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    // =======================
    // 📚 BORROW A BOOK
    // =======================
    @PostMapping
    public BorrowRecord borrow(@RequestBody Map<String, Integer> payload) throws ExceptionFound {

        Integer userId = payload.get("userId");
        Integer bookId = payload.get("bookId");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ExceptionFound("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ExceptionFound("Book not found"));

        return borrowService.borrowBook(user, book);
    }

    // =======================
    // 🔁 RETURN A BOOK (✅ FIXED)
    // =======================
    @PostMapping("/return/{borrowId}")
    public BorrowRecord returnBook(@PathVariable Integer borrowId) throws ExceptionFound {
        return borrowService.returnBook(borrowId);
    }

    // =======================
    // ⭐ RATE A BOOK
    // =======================
    @PostMapping("/{borrowId}/rate")
    public BorrowRecord rateBook(
            @PathVariable Integer borrowId,
            @RequestBody Map<String, Integer> payload) throws ExceptionFound {

        Integer rating = payload.get("rating");

        if (rating == null || rating < 1 || rating > 5) {
            throw new ExceptionFound("Rating must be between 1 and 5");
        }

        BorrowRecord record = borrowRecordRepository.findById(borrowId)
                .orElseThrow(() -> new ExceptionFound("Borrow record not found"));

        if (record.getReturnDate() == null) {
            throw new ExceptionFound("You can rate only after returning this book");
        }

        record.setRating(rating);
        return borrowRecordRepository.save(record);
    }

    // =======================
    // 👤 USER BORROWS
    // =======================
    @GetMapping("/user/{userId}")
    public List<BorrowRecord> getByUser(@PathVariable Integer userId) throws ExceptionFound {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ExceptionFound("User not found"));

        return borrowService.findByUser(user);
    }

    // =======================
    // 🛠 ADMIN: ALL BORROWS
    // =======================
    @GetMapping("/all")
    public List<BorrowRecord> getAll() {
        return borrowService.findAll();
    }

    // =======================
    // 🔍 SINGLE BORROW (Fine page)
    // =======================
    @GetMapping("/{id}")
    public BorrowRecord getBorrowRecordById(@PathVariable Integer id) throws ExceptionFound {
        return borrowRecordRepository.findById(id)
                .orElseThrow(() -> new ExceptionFound("Borrow record not found"));
    }
}
