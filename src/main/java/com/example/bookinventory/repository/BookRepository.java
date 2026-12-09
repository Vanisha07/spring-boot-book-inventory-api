
package com.example.bookinventory.repository;

import com.example.bookinventory.model.Book;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {

    private final Map<Long, Book> books = new HashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    // Save a new book with an automatically generated ID
    public Book save(Book book) {
        Long id = idGenerator.getAndIncrement();
        book.setId(id);

        books.put(id, book);

        return book;
    }

    // Find a book using its ID
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    // Retrieve all books
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    // Check whether an ISBN already exists
    public boolean existsByIsbn(String isbn) {
        return books.values()
                .stream()
                .anyMatch(book -> book.getIsbn().equals(isbn));
    }
}
