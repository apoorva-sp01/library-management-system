package com.library.proj.Service;

import com.library.proj.Entity.Book;
import com.library.proj.Entity.BorrowRecord;
import com.library.proj.Entity.User;
import com.library.proj.Error.ExceptionFound;

import java.util.List;

public interface BorrowService {

    BorrowRecord borrowBook(User user, Book book) throws ExceptionFound;

    BorrowRecord returnBook(Integer borrowId) throws ExceptionFound;

    List<BorrowRecord> findByUser(User user);

    List<BorrowRecord> findAll();
}
