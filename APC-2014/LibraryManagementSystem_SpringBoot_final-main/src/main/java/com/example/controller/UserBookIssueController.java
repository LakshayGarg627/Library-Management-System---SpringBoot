package com.example.controller;

import com.example.entity.UserBookIssue;
import com.example.service.UserBookIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import com.example.entity.Librarian;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.view.RedirectView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/issues")
public class UserBookIssueController {

    @Autowired
    private UserBookIssueService userBookIssueService;

    @GetMapping
    public List<UserBookIssue> getAllIssues() {
        return userBookIssueService.getAllIssues();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserBookIssue> getIssueById(@PathVariable Long id) {
        return userBookIssueService.getIssueById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public List<UserBookIssue> getIssuesByUserId(@PathVariable Long userId) {
        return userBookIssueService.getIssuesByUserId(userId);
    }

    @GetMapping("/overdue")
    public List<UserBookIssue> getOverdueBooks() {
        return userBookIssueService.getOverdueBooks();
    }

    @PostMapping("/issue")
    public ResponseEntity<UserBookIssue> issueBook(@RequestBody UserBookIssue issue, HttpSession session) { // <-- ADD HttpSession
        // 1. Get the logged-in librarian from the session
        Librarian librarian = (Librarian) session.getAttribute("librarian");

        // 2. Check if a librarian is actually logged in
        if (librarian == null) {
            // If not, deny the request as unauthorized
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        // 3. Set the logged-in librarian on the issue record
        issue.setLibrarian(librarian);

        // 4. Proceed with issuing the book
        UserBookIssue newIssue = userBookIssueService.issueBook(issue);
        return new ResponseEntity<>(newIssue, HttpStatus.CREATED);
    }

    // @PutMapping("/return/{issueId}")
    // public ResponseEntity<UserBookIssue> returnBook(@PathVariable Long issueId) {
    //     return userBookIssueService.returnBook(issueId)
    //             .map(ResponseEntity::ok)
    //             .orElse(ResponseEntity.notFound().build());
    // }
    @PostMapping("/return/{issueId}")
public RedirectView returnBook(@PathVariable Long issueId, RedirectAttributes redirectAttributes) {
    Optional<UserBookIssue> returned = userBookIssueService.returnBook(issueId);
    if (returned.isPresent()) {
        redirectAttributes.addFlashAttribute("success", "Book returned successfully!");
    } else {
        redirectAttributes.addFlashAttribute("error", "Failed to return book.");
    }
    return new RedirectView("/librarian/return-book");
}

}