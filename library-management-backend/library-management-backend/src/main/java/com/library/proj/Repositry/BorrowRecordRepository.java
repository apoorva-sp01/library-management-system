package com.library.proj.Repositry;

import com.library.proj.Entity.BorrowRecord;
import com.library.proj.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Integer> {

    List<BorrowRecord> findByUser(User user);
}
