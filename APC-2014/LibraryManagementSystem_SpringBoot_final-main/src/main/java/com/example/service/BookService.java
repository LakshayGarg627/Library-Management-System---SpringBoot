package com.example.service;

import com.example.entity.Book;
import com.example.repository.BookRepository;
import com.example.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.entity.Category;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;
    
    @Autowired 
    private CategoryRepository categoryRepository;

    /**
     * Creates and saves a new book.
     */
    public Book addBook(Book book) {
        // The controller now handles the null check, so this service can be simpler.
        
        // Find the full, "real" category object from the database
        Category category = categoryRepository.findById(book.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + book.getCategory().getId()));

        // Set the real category on the book object before saving
        book.setCategory(category);
        
        return bookRepository.save(book);
    }
    

    /**
     * Retrieves a book by its ID.
     */
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    /**
     * Retrieves a book by its exact title (case-insensitive).
     */
    public Optional<Book> getBookByTitle(String title) {
        // This now correctly calls the method in your repository
        return bookRepository.findByTitleIgnoreCase(title);
    }

    /**
     * Retrieves all books from the database.
     */
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * Updates an existing book.
     */
    public Book updateBook(Long id, Book updatedBookDetails) {
        return bookRepository.findById(id)
                .map(existingBook -> {
                    existingBook.setTitle(updatedBookDetails.getTitle());
                    existingBook.setAuthor(updatedBookDetails.getAuthor());
                    existingBook.setCategory(updatedBookDetails.getCategory());
                    return bookRepository.save(existingBook);
                })
                .orElse(null); // Or throw an exception if not found
    }

    /**
     * Deletes a book by its ID.
     */
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    /**
     * Finds all books belonging to a specific category.
     */
    @Transactional(readOnly = true)
    public List<Book> getBooksByCategory(Long categoryId) {
        return bookRepository.findByCategoryId(categoryId);
    }
    
    /**
     * Searches for books where the title contains the given string (case-insensitive).
     */
    @Transactional(readOnly = true)
    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
    
    /**
     * Searches for books where the author contains the given string (case-insensitive).
     */
    @Transactional(readOnly = true)
    public List<Book> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
}