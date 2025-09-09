package com.example.demo_spring_project.repositories;

import com.example.demo_spring_project.models.Book;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository // default scope = singleton
public class BookRepository {

    private final Map<Long, Book> bookStore = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public Map<Long, Book> getBookStore() {
        return bookStore;
    }

    public AtomicLong getIdGenerator() {
        return idGenerator;
    }

    // Add a book to the repository
    public Book save(Book book) {
        long id = idGenerator.incrementAndGet();
        book.setId(id);
        bookStore.put(id, book);
        return book;
    }

    // Preload 20 books when the application starts
    @PostConstruct
    public void init() {
        save(new Book(null, "The Hobbit", "J.R.R. Tolkien", "Fantasy", 10));
        save(new Book(null, "1984", "George Orwell", "Dystopian", 15));
        save(new Book(null, "To Kill a Mockingbird", "Harper Lee", "Classic", 12));
        save(new Book(null, "Pride and Prejudice", "Jane Austen", "Romance", 8));
        save(new Book(null, "The Great Gatsby", "F. Scott Fitzgerald", "Classic", 6));
        save(new Book(null, "Moby Dick", "Herman Melville", "Adventure", 5));
        save(new Book(null, "The Catcher in the Rye", "J.D. Salinger", "Classic", 7));
        save(new Book(null, "The Lord of the Rings", "J.R.R. Tolkien", "Fantasy", 20));
        save(new Book(null, "Harry Potter", "J.K. Rowling", "Fantasy", 25));
        save(new Book(null, "The Alchemist", "Paulo Coelho", "Philosophy", 14));
        save(new Book(null, "War and Peace", "Leo Tolstoy", "Historical", 9));
        save(new Book(null, "Crime and Punishment", "Fyodor Dostoevsky", "Classic", 11));
        save(new Book(null, "Brave New World", "Aldous Huxley", "Dystopian", 13));
        save(new Book(null, "Animal Farm", "George Orwell", "Satire", 17));
        save(new Book(null, "Don Quixote", "Miguel de Cervantes", "Adventure", 4));
        save(new Book(null, "Hamlet", "William Shakespeare", "Drama", 16));
        save(new Book(null, "The Odyssey", "Homer", "Epic", 10));
        save(new Book(null, "Jane Eyre", "Charlotte Brontë", "Classic", 7));
        save(new Book(null, "Wuthering Heights", "Emily Brontë", "Classic", 6));
        save(new Book(null, "The Divine Comedy", "Dante Alighieri", "Epic", 3));
    }
}