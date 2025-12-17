package com.library.proj.Service;

import com.library.proj.Entity.Book;

import java.util.List;

public interface BookService {

    Book addBook(Book book);
    public Book updateCopies(Integer id, Integer copies);


    void deleteBook(Integer id);

    List<Book> findAll();

    Book findById(Integer id);
}
