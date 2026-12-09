
package com.example.bookinventory.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.example.bookinventory.model.Book;
import com.example.bookinventory.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Constructor injection
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Add a new book
    public Book addBook(Book book) {

        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new IllegalArgumentException(
                "A book with this ISBN already exists"
            );
        }

        return bookRepository.save(book);
    }

    // Retrieve a book by ID
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() ->
                    new NoSuchElementException(
                        "Book not found with ID: " + id
                    )
                );
    }

    // Retrieve all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}
