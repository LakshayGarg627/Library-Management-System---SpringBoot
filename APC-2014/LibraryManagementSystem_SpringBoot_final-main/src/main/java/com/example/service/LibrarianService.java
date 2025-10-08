package com.example.service;

import com.example.entity.Librarian;
import com.example.repository.LibrarianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibrarianService {

    @Autowired
    private LibrarianRepository librarianRepository;

    public Librarian addLibrarian(Librarian librarian) {
        // Consider adding password encoding here for security in a real application
        return librarianRepository.save(librarian);
    }

    public Optional<Librarian> getLibrarianById(Long id) {
        return librarianRepository.findById(id);
    }

    public List<Librarian> getAllLibrarians() {
        return librarianRepository.findAll();
    }

    public Librarian updateLibrarian(Long id, Librarian librarianDetails) {
        return librarianRepository.findById(id)
                .map(librarian -> {
                    librarian.setName(librarianDetails.getName());
                    librarian.setEmail(librarianDetails.getEmail());
                    // It's common to handle password updates separately for security
                    if (librarianDetails.getPassword() != null && !librarianDetails.getPassword().isEmpty()) {
                        librarian.setPassword(librarianDetails.getPassword());
                    }
                    return librarianRepository.save(librarian);
                })
                .orElse(null);
    }

    public void deleteLibrarian(Long id) {
        librarianRepository.deleteById(id);
    }

    /**
     * Handles librarian login.
     * Note: Storing and comparing plain-text passwords is not secure.
     * In a real app, use a library like Spring Security for password hashing.
     */
    public Optional<Librarian> login(String email, String password) {
        return librarianRepository.findByEmailAndPassword(email, password);
    }
}