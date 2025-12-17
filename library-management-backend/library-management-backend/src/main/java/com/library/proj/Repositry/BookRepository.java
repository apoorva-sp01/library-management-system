package com.library.proj.Repositry;

import com.library.proj.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {

    // CASE-INSENSITIVE duplicate check
    boolean existsByTitleIgnoreCase(String title);
}
