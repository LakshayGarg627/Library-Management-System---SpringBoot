package com.example.service;

import com.example.entity.Librarian;
import com.example.repository.LibrarianRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyString; // <-- IMPORT ADDED HERE

@ExtendWith(MockitoExtension.class)
public class LibrarianServiceTests {

    @Mock
    private LibrarianRepository librarianRepository;

    @InjectMocks
    private LibrarianService librarianService;

    @Test
    public void whenLogin_withCorrectCredentials_shouldReturnLibrarian() {
        Librarian librarian = new Librarian("Admin", "admin@library.com", "password");
        when(librarianRepository.findByEmailAndPassword("admin@library.com", "password"))
                .thenReturn(Optional.of(librarian));

        Optional<Librarian> result = librarianService.login("admin@library.com", "password");

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Admin");
    }

    @Test
    public void whenLogin_withIncorrectCredentials_shouldReturnEmpty() {
        when(librarianRepository.findByEmailAndPassword(anyString(), anyString())).thenReturn(Optional.empty());

        Optional<Librarian> result = librarianService.login("admin@library.com", "wrongpassword");

        assertThat(result).isNotPresent();
    }
}