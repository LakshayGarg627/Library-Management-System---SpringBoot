package com.example.controller;

import com.example.entity.Book;
import com.example.entity.Category;
import com.example.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class) // Focus only on the BookController
public class BookControllerTests {

    @Autowired
    private MockMvc mockMvc; // To perform fake HTTP requests

    @MockBean
    private BookService bookService; // Provide a mock of the service

    @Autowired
    private ObjectMapper objectMapper; // To convert objects to JSON strings

    private Book book;

    @BeforeEach
    void setUp() {
        Category category = new Category("Technology");
        book = new Book("Spring Boot in Action", "Craig Walls", category);
    }

    @Test
    public void whenGetAllBooks_thenReturnListOfBooks() throws Exception {
        when(bookService.getAllBooks()).thenReturn(Collections.singletonList(book));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].title").value("Spring Boot in Action"));
    }

    @Test
    public void whenGetBookById_withValidId_thenReturnBook() throws Exception {
        when(bookService.getBookById(1L)).thenReturn(Optional.of(book));

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.author").value("Craig Walls"));
    }

    @Test
    public void whenGetBookById_withInvalidId_thenReturnNotFound() throws Exception {
        when(bookService.getBookById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/books/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void whenCreateBook_thenReturnCreatedBook() throws Exception {
        when(bookService.addBook(any(Book.class))).thenReturn(book);

        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Spring Boot in Action"));
    }
    
    @Test
    public void whenUpdateBook_thenReturnUpdatedBook() throws Exception {
        when(bookService.updateBook(eq(1L), any(Book.class))).thenReturn(book);

        mockMvc.perform(put("/api/books/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(book)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Spring Boot in Action"));
    }

    @Test
    public void whenDeleteBook_thenReturnNoContent() throws Exception {
        when(bookService.getBookById(1L)).thenReturn(Optional.of(book)); // Needed for the check in the controller

        mockMvc.perform(delete("/api/books/1"))
                .andExpect(status().isNoContent());
    }
}