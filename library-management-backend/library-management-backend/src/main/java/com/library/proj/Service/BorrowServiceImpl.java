package com.library.proj.Service;

import com.library.proj.Entity.Book;
import com.library.proj.Entity.BorrowRecord;
import com.library.proj.Entity.User;
import com.library.proj.Error.ExceptionFound;
import com.library.proj.Repositry.BookRepository;
import com.library.proj.Repositry.BorrowRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    /**
     * ⭐ Calculate fine ONLY if overdue
     * ❌ Never auto-set finePaid here
     */
    private void calculateFineIfOverdue(BorrowRecord record) {

        // Already returned → do nothing
        if (record.getReturnDate() != null) {
            return;
        }

        Date today = new Date();

        // Not overdue → no fine
        if (record.getDueDate() == null || !today.after(record.getDueDate())) {
            record.setFineAmount(0.0);
            return;
        }

        // Overdue → calculate fine
        long diffMillis = today.getTime() - record.getDueDate().getTime();
        long daysLate = diffMillis / (1000 * 60 * 60 * 24);

        if (daysLate < 1) {
            daysLate = 1;
        }

        double finePerDay = (record.getBook().getFinePerDay() != null)
                ? record.getBook().getFinePerDay()
                : 10.0;

        record.setFineAmount(daysLate * finePerDay);
        // ❌ DO NOT set finePaid here
    }

    // =========================
    // 📚 BORROW BOOK
    // =========================
    @Override
    public BorrowRecord borrowBook(User user, Book book) throws ExceptionFound {

        if (book.getAvailableCopies() <= 0) {
            throw new ExceptionFound("No copies available for this book");
        }

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);

        Date now = new Date();
        record.setBorrowDate(now);

        Calendar cal = Calendar.getInstance();
        cal.setTime(now);
        cal.add(Calendar.DAY_OF_MONTH, 14);
        record.setDueDate(cal.getTime());

        // Reduce available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        // Initial fine values
        record.setFineAmount(0.0);
        record.setFinePaid(false);

        return borrowRecordRepository.save(record);
    }

    // =========================
    // 🔁 RETURN BOOK (✅ FIXED)
    // =========================
    @Override
    public BorrowRecord returnBook(Integer borrowId) throws ExceptionFound {

        BorrowRecord record = borrowRecordRepository.findById(borrowId)
                .orElseThrow(() -> new ExceptionFound("Borrow record not found"));

        // Already returned
        if (record.getReturnDate() != null) {
            return record;
        }

        // Calculate fine before return
        calculateFineIfOverdue(record);

        // ⛔ Overdue but fine NOT paid → frontend handles payment
        if (record.getFineAmount() > 0 && !record.getFinePaid()) {
            return record;
        }

        // ✅ Allow return
        record.setReturnDate(new Date());

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return borrowRecordRepository.save(record);
    }

    // =========================
    // 👤 FIND BY USER
    // =========================
    @Override
    public List<BorrowRecord> findByUser(User user) {

        List<BorrowRecord> list = borrowRecordRepository.findByUser(user);

        for (BorrowRecord record : list) {
            calculateFineIfOverdue(record);
            borrowRecordRepository.save(record);
        }

        return list;
    }

    // =========================
    // 🛠 FIND ALL (ADMIN)
    // =========================
    @Override
    public List<BorrowRecord> findAll() {

        List<BorrowRecord> list = borrowRecordRepository.findAll();

        for (BorrowRecord record : list) {
            calculateFineIfOverdue(record);
            borrowRecordRepository.save(record);
        }

        return list;
    }
}
