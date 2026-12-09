
package com.example.bookinventory.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.bookinventory.model.Book;
import com.example.bookinventory.repository.BookRepository;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book();
        book.setId(1L);
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setIsbn("9780132350884");
        book.setGenre("Technology");
        book.setPrice(new BigDecimal("45.99"));
        book.setAvailableCopies(5);
    }

    @Test
    void shouldAddBookSuccessfully() {
        when(bookRepository.existsByIsbn(book.getIsbn()))
                .thenReturn(false);

        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.addBook(book);

        assertNotNull(result);
        assertEquals("Clean Code", result.getTitle());
        verify(bookRepository).save(book);
    }

    @Test
    void shouldThrowExceptionWhenIsbnAlreadyExists() {
        when(bookRepository.existsByIsbn(book.getIsbn()))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(book));

        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    void shouldReturnBookWhenIdExists() {
        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertEquals("Clean Code", result.getTitle());
        assertEquals(1L, result.getId());
    }

    @Test
    void shouldThrowExceptionWhenBookDoesNotExist() {
        when(bookRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class,
                () -> bookService.getBookById(99L));
    }

    @Test
    void shouldReturnAllBooks() {
        when(bookRepository.findAll())
                .thenReturn(List.of(book));

        List<Book> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("Clean Code", result.get(0).getTitle());
    }
}
