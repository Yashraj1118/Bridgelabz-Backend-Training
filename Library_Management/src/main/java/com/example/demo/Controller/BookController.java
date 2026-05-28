package com.example.demo.Controller;

import com.example.demo.Entity.Book;
import com.example.demo.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")

public class BookController {

    private final BookService bookService;

    //@Autowired

    public BookController(BookService bookService){
        this.bookService=bookService;
    }

    @PostMapping("/add")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return new ResponseEntity<Book> (bookService.addBook(book) ,HttpStatus.CREATED);
    }

    @GetMapping("/get-all")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PutMapping("update/{id}")
    public Book updateBook(@PathVariable int id,
                           @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("delete/{id}")
    public String deleteBook(@PathVariable int id) {
        return bookService.deleteBook(id);
    }
}