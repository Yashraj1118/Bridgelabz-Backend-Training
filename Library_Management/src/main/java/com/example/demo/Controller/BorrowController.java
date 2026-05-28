package com.example.demo.Controller;

import com.example.demo.Service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping("/borrow/{userId}/{bookId}")
    public String borrowBook(@PathVariable int userId,
                             @PathVariable int bookId) {
        return borrowService.borrowBook(userId, bookId);
    }


    @PostMapping("/return/{userId}/{bookId}")
    public String returnBook(@PathVariable int userId,
                             @PathVariable int bookId) {
        return borrowService.returnBook(userId, bookId);
    }
}