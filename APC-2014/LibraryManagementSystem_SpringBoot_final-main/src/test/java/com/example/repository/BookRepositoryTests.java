package com.example.repository;

import com.example.entity.Book;
import com.example.entity.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest // Configures an in-memory database for testing the repository layer
public class BookRepositoryTests {

    @Autowired
    private TestEntityManager entityManager; // A helper class to prepare data in the database

    @Autowired
    private BookRepository bookRepository;

    private Category savedCategory;

    @BeforeEach // This method runs before each @Test
    void setUp() {
        // Arrange: Create and save a category that our books can use
        Category techCategory = new Category("Technology");
        savedCategory = entityManager.persistAndFlush(techCategory); // Persist returns the managed entity

        Book book1 = new Book("Spring in Action", "Craig Walls", savedCategory);
        entityManager.persist(book1);

        Book book2 = new Book("Clean Code", "Robert C. Martin", savedCategory);
        entityManager.persist(book2);
        
        entityManager.flush();
    }

    @Test
    public void whenFindByTitleIgnoreCase_thenReturnBook() {
        // Act
        Optional<Book> foundBook = bookRepository.findByTitleIgnoreCase("clean code");

        // Assert
        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getAuthor()).isEqualTo("Robert C. Martin");
    }

    @Test
    public void whenFindByAuthorContainingIgnoreCase_thenReturnBooks() {
        // Act
        List<Book> books = bookRepository.findByAuthorContainingIgnoreCase("martin");

        // Assert
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Clean Code");
    }
    
    @Test
    public void whenFindByCategoryId_thenReturnBooks() {
        // Act
        List<Book> books = bookRepository.findByCategoryId(savedCategory.getId());
        
        // Assert
        assertThat(books).hasSize(2);
    }
}