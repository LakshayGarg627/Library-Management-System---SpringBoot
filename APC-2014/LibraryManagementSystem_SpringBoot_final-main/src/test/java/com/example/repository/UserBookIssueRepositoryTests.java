package com.example.repository;

import com.example.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserBookIssueRepositoryTests {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserBookIssueRepository userBookIssueRepository;

    private User user;
    private Book book;
    private Librarian librarian;

    @BeforeEach
    void setUp() {
        user = entityManager.persist(new User("Test User", "test@user.com", "555-0101", "pw"));
        Category category = entityManager.persist(new Category("Fantasy"));
        book = entityManager.persist(new Book("The Hobbit", "J.R.R. Tolkien", category));
        librarian = entityManager.persist(new Librarian("Admin", "admin@library.com", "adminpw"));

        // An issued book (not overdue)
        UserBookIssue issue1 = new UserBookIssue(user, book, librarian, LocalDate.now(), LocalDate.now().plusDays(10), "ISSUED");
        entityManager.persist(issue1);

        // An overdue book
        UserBookIssue issue2 = new UserBookIssue(user, book, librarian, LocalDate.now().minusDays(20), LocalDate.now().minusDays(5), "ISSUED");
        entityManager.persist(issue2);
        
        // A returned book
        UserBookIssue issue3 = new UserBookIssue(user, book, librarian, LocalDate.now().minusDays(30), LocalDate.now().minusDays(20), "RETURNED");
        entityManager.persist(issue3);

        entityManager.flush();
    }

    @Test
    public void whenFindByUserId_thenReturnIssues() {
        List<UserBookIssue> issues = userBookIssueRepository.findByUserId(user.getId());
        assertThat(issues).hasSize(3);
    }

    @Test
    public void whenFindByStatus_thenReturnIssues() {
        List<UserBookIssue> issuedBooks = userBookIssueRepository.findByStatus("ISSUED");
        assertThat(issuedBooks).hasSize(2);
    }

    @Test
    public void whenFindByStatusAndReturnDateBefore_thenReturnOverdueIssues() {
        List<UserBookIssue> overdueBooks = userBookIssueRepository.findByStatusAndReturnDateBefore("ISSUED", LocalDate.now());
        assertThat(overdueBooks).hasSize(1);
    }
}