package com.example.service;

import com.example.entity.UserBookIssue;
import com.example.repository.UserBookIssueRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserBookIssueServiceTests {

    @Mock
    private UserBookIssueRepository userBookIssueRepository;

    @InjectMocks
    private UserBookIssueService userBookIssueService;

    @Test
    public void whenIssueBook_shouldSetStatusAndIssueDate() {
        UserBookIssue newIssue = new UserBookIssue();
        when(userBookIssueRepository.save(any(UserBookIssue.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UserBookIssue issuedBook = userBookIssueService.issueBook(newIssue);

        assertThat(issuedBook.getStatus()).isEqualTo("ISSUED");
        assertThat(issuedBook.getIssueDate()).isEqualTo(LocalDate.now());
        assertThat(issuedBook.getReturnDate()).isEqualTo(LocalDate.now().plusDays(14));
    }
    
    @Test
    public void whenReturnBook_shouldSetStatusAndReturnDate() {
        UserBookIssue existingIssue = new UserBookIssue();
        // ID is NOT set manually.
        existingIssue.setStatus("ISSUED");
        
        when(userBookIssueRepository.findById(1L)).thenReturn(Optional.of(existingIssue));
        when(userBookIssueRepository.save(any(UserBookIssue.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Optional<UserBookIssue> returnedIssue = userBookIssueService.returnBook(1L);

        assertThat(returnedIssue).isPresent();
        assertThat(returnedIssue.get().getStatus()).isEqualTo("RETURNED");
        assertThat(returnedIssue.get().getReturnDate()).isEqualTo(LocalDate.now());
    }
}