package com.example.demo_spring_project.controllers;

import com.example.demo_spring_project.models.Book;
import com.example.demo_spring_project.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;


    public BookController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Add new book
    @PostMapping("/add")
    public Book addBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    // Get book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookRepository.getBookStore().get(id);
    }

    // Get books by author
    @GetMapping("/author/{author}")
    public List<Book> getBooksByAuthor(@PathVariable String author) {
        return bookRepository.getBookStore().values().stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    // Get books by genre
    @GetMapping("/genre/{genre}")
    public List<Book> getBooksByGenre(@PathVariable String genre) {
        return bookRepository.getBookStore().values().stream()
                .filter(b -> b.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    // Buy a book (decrease quantity by 1)
    @PostMapping("/buy/{id}")
    public String buyBook(@PathVariable Long id) {
        Book book = bookRepository.getBookStore().get(id);
        if (book != null && book.getQuantity() > 0) {
            book.setQuantity(book.getQuantity() - 1);
            return "You bought: " + book.getTitle();
        }
        return "Book not available.";
    }

    // Sell book (increase quantity by 1)
    @PostMapping("/sell/{id}")
    public String sellBook(@PathVariable Long id) {
        Book book = bookRepository.getBookStore().get(id);
        if (book != null) {
            book.setQuantity(book.getQuantity() + 1);
            return "You sold: " + book.getTitle();
        }
        return "Book not found.";
    }

    // Get all books
    @GetMapping
    public Collection<Book> getAllBooks() {
        return bookRepository.getBookStore().values();
    }

    // Custom endpoint: delete a book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        Book removed = bookRepository.getBookStore().remove(id);
        return (removed != null) ? "Deleted: " + removed.getTitle() : "Book not found.";
    }
}
