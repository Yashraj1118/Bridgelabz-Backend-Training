package com.example.demo.Repository;

import com.example.demo.Entity.BorrowRecord;
import com.example.demo.Entity.Book;
import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BorrowRepository extends JpaRepository<BorrowRecord, Integer> {


    List<BorrowRecord> findByUserAndReturnDateIsNull(User user);

    Optional<BorrowRecord> findByUserAndBookAndReturnDateIsNull(User user, Book book);
}