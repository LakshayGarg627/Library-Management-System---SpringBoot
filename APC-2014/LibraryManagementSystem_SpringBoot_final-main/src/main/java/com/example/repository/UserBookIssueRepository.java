package com.example.repository;

import com.example.entity.UserBookIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserBookIssueRepository extends JpaRepository<UserBookIssue, Long> {

    List<UserBookIssue> findByUserId(Long userId);

    // New method for librarian profile
    List<UserBookIssue> findByLibrarianId(Long librarianId);

    List<UserBookIssue> findByBookId(Long bookId);

    List<UserBookIssue> findByStatus(String status);

    List<UserBookIssue> findByStatusAndReturnDateBefore(String status, LocalDate date);
    
}
