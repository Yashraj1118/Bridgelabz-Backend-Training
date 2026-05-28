package com.example.demo.Service;

import com.example.demo.Entity.*;
import com.example.demo.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowService {

    @Autowired
    private BorrowRepository borrowRepo;

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private UserRepository userRepo;

    private static final double FINE_PER_DAY = 2.0;

    public String borrowBook(int userId, int bookId) {

        User user = userRepo.findById(userId).get();
        Book book = bookRepo.findById(bookId).get();

        Optional<BorrowRecord> alreadyBorrowed = borrowRepo.findByUserAndBookAndReturnDateIsNull(user, book);
        if (alreadyBorrowed.isPresent()) {
            return " You already have this book!";
        }

        List<BorrowRecord> myBooks =
                borrowRepo.findByUserAndReturnDateIsNull(user);

        if (myBooks.size() >= 3) {
            return " Limit reached! You already have 3 books borrowed. Return one first!";
        }


        if (book.getAvailableCopies() <= 0) {
            return " Book not available right now!";
        }

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        record.setReturnDate(null);
        record.setFine(0);


        borrowRepo.save(record);
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);

        return "Book Borrowed Successfully! Due date is: "+ record.getDueDate();
    }

    public String returnBook(int userId, int bookId) {

        User user = userRepo.findById(userId).get();
        Book book = bookRepo.findById(bookId).get();


        Optional<BorrowRecord> opt =
                borrowRepo.findByUserAndBookAndReturnDateIsNull(user, book);

        if (opt.isEmpty()) {
            return "You have not borrowed this book!";
        }

        BorrowRecord record = opt.get();

        LocalDate today   = LocalDate.now();
        LocalDate dueDate = record.getDueDate();

        record.setReturnDate(today);
        double fine = 0;

        if (today.isAfter(dueDate)) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, today);
            fine = daysLate * FINE_PER_DAY;
        }

        record.setFine(fine);

        borrowRepo.save(record);
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepo.save(book);

        if (fine > 0) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, today);
            return " Book Returned Late by: " + daysLate + " days | Fine: Rs." + fine;
        }

        return "Book Returned Successfully!";
    }
}