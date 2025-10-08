package com.example.repository;

import com.example.entity.Librarian;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class LibrarianRepositoryTests {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private LibrarianRepository librarianRepository;

    @BeforeEach
    void setUp() {
        Librarian librarian = new Librarian("Admin User", "admin@example.com", "securepassword");
        entityManager.persistAndFlush(librarian);
    }

    @Test
    public void whenFindByEmailAndPassword_withCorrectCredentials_thenReturnLibrarian() {
        // Act
        Optional<Librarian> foundLibrarian = librarianRepository.findByEmailAndPassword("admin@example.com", "securepassword");

        // Assert
        assertThat(foundLibrarian).isPresent();
        assertThat(foundLibrarian.get().getName()).isEqualTo("Admin User");
    }

    @Test
    public void whenFindByEmailAndPassword_withIncorrectPassword_thenReturnEmpty() {
        // Act
        Optional<Librarian> foundLibrarian = librarianRepository.findByEmailAndPassword("admin@example.com", "wrongpassword");

        // Assert
        assertThat(foundLibrarian).isNotPresent();
    }
}