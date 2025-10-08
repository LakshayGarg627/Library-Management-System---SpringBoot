package com.example.controller;

import com.example.entity.Book;
import com.example.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller; // <-- CHANGE THIS IMPORT
import org.springframework.web.bind.annotation.ModelAttribute;
import com.example.entity.Category;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/api/books") // Base URL for all book-related endpoints
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * GET /api/books : Get all books.
     * Can also search by title or author using request parameters.
     * Example: /api/books?title=Dune
     * Example: /api/books?author=Herbert
     */
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {
        
        if (title != null) {
            return ResponseEntity.ok(bookService.searchBooksByTitle(title));
        }
        if (author != null) {
            return ResponseEntity.ok(bookService.searchBooksByAuthor(author));
        }
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @ModelAttribute("newBook")
    public Book getBook() {
        Book book = new Book();
        book.setCategory(new Category());
        return book;
    }

    /**
     * GET /api/books/{id} : Get a single book by its ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/books : Create a new book.
     */
    @PostMapping
    public String createBook(@ModelAttribute("newBook") Book book, RedirectAttributes redirectAttributes) {
        try {
            // Validate that required fields are present
            if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Please enter a book title.");
                redirectAttributes.addFlashAttribute("newBook", book);
                return "redirect:/librarian/manage-books";
            }
            
            if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
                redirectAttributes.addFlashAttribute("error", "Please enter an author name.");
                redirectAttributes.addFlashAttribute("newBook", book);
                return "redirect:/librarian/manage-books";
            }
            
            if (book.getCategory() == null || book.getCategory().getId() == null) {
                redirectAttributes.addFlashAttribute("error", "Please select a category.");
                redirectAttributes.addFlashAttribute("newBook", book);
                return "redirect:/librarian/manage-books";
            }

            bookService.addBook(book);
            redirectAttributes.addFlashAttribute("success", "Book added successfully!");
            return "redirect:/librarian/manage-books";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error adding book: " + e.getMessage());
            redirectAttributes.addFlashAttribute("newBook", book);
            return "redirect:/librarian/manage-books";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/librarian/manage-books";
    }


    /**
     * PUT /api/books/{id} : Update an existing book.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Book updatedBook = bookService.updateBook(id, bookDetails);
        if (updatedBook != null) {
            return ResponseEntity.ok(updatedBook);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * GET /api/books/category/{categoryId} : Get all books for a specific category.
     */
    @GetMapping("/category/{categoryId}")
    public List<Book> getBooksByCategory(@PathVariable Long categoryId) {
        return bookService.getBooksByCategory(categoryId);
    }
}