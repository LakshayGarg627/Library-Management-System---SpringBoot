package com.example.service;

import com.example.entity.UserBookIssue;
import com.example.repository.UserBookIssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.User;
import com.example.entity.Book;
import com.example.repository.UserRepository;
import com.example.repository.BookRepository;
import com.example.repository.LibrarianRepository;
import com.example.entity.Librarian;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserBookIssueService {

    @Autowired
    private UserBookIssueRepository userBookIssueRepository;

      @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private LibrarianRepository librarianRepository;
    
    /**
     * Issues a book to a user.
     */
    public UserBookIssue issueBook(UserBookIssue issue) {
    User user = userRepository.findById(issue.getUser().getId())
                  .orElseThrow(() -> new RuntimeException("User not found"));
    Book book = bookRepository.findById(issue.getBook().getId())
                  .orElseThrow(() -> new RuntimeException("Book not found"));

    issue.setUser(user);
    issue.setBook(book);
    issue.setIssueDate(LocalDate.now());
    issue.setStatus("ISSUED");

    return userBookIssueRepository.save(issue);
}


    /**
     * Marks a book as returned.
     */
    public Optional<UserBookIssue> returnBook(Long issueId) {
        return userBookIssueRepository.findById(issueId)
                .map(issue -> {
                    issue.setStatus("RETURNED");
                    issue.setReturnDate(LocalDate.now());
                    return userBookIssueRepository.save(issue);
                });
    }

    public Optional<UserBookIssue> getIssueById(Long id) {
        return userBookIssueRepository.findById(id);
    }
    
    public List<UserBookIssue> getAllIssues() {
        return userBookIssueRepository.findAll();
    }
    
    public List<UserBookIssue> getIssuesByUserId(Long userId) {
        return userBookIssueRepository.findByUserId(userId);
    }

    // New method for librarian profile
    public List<UserBookIssue> getIssuesByLibrarianId(Long librarianId) {
        return userBookIssueRepository.findByLibrarianId(librarianId);
    }
    
    public List<UserBookIssue> getOverdueBooks() {
        return userBookIssueRepository.findByStatusAndReturnDateBefore("ISSUED", LocalDate.now());
    }

    public List<UserBookIssue> getIssuesByStatus(String status) {
    return userBookIssueRepository.findByStatus(status);
}

}