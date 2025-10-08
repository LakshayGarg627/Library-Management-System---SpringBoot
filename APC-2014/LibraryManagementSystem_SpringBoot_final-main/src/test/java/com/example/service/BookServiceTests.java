package com.example.service;

import com.example.entity.Book;
import com.example.entity.Category;
import com.example.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTests {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;
    private Category category;

    @BeforeEach
    void setUp() {
        // Arrange: Create some sample objects to use in our tests
        category = new Category("Science Fiction");
        // ID is NOT set manually. We don't need it for mock tests.

        book = new Book("Dune", "Frank Herbert", category);
        // ID is NOT set manually.
    }

    @Test
    public void whenGetAllBooks_shouldReturnBookList() {
        when(bookRepository.findAll()).thenReturn(Collections.singletonList(book));
        List<Book> bookList = bookService.getAllBooks();
        assertThat(bookList).isNotNull();
        assertThat(bookList.size()).isEqualTo(1);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    public void whenGetBookById_shouldReturnBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Optional<Book> foundBook = bookService.getBookById(1L);
        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getAuthor()).isEqualTo("Frank Herbert");
    }
    
    @Test
    public void whenAddBook_shouldReturnSavedBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(book);
        Book newBook = new Book("Dune", "Frank Herbert", category);
        Book savedBook = bookService.addBook(newBook);
        assertThat(savedBook).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("Dune");
        verify(bookRepository, times(1)).save(any(Book.class));
    }
}