package com.example.demo.Service;

import com.example.demo.Entity.Book;
import com.example.demo.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepo;

    public Book addBook(Book book) {
        book.setAvailableCopies(book.getTotalCopies());
        return bookRepo.save(book);
    }


    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Book updateBook(int id, Book updatedBook) {
        Book existing = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        existing.setTitle(updatedBook.getTitle());
        existing.setAuthor(updatedBook.getAuthor());
        existing.setTotalCopies(updatedBook.getTotalCopies());
        existing.setAvailableCopies(updatedBook.getAvailableCopies());

        return bookRepo.save(existing);
    }

    public String deleteBook(int id) {
        bookRepo.deleteById(id);
        return "Book deleted successfully with id: " + id;
    }
}