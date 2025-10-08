package com.example.controller;

import com.example.entity.UserBookIssue;
import com.example.service.UserBookIssueService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserBookIssueController.class)
public class UserBookIssueControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserBookIssueService userBookIssueService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void whenGetIssuesByUserId_shouldReturnIssuesList() throws Exception {
        // Arrange
        UserBookIssue issue = new UserBookIssue();
        issue.setStatus("ISSUED");
        when(userBookIssueService.getIssuesByUserId(1L)).thenReturn(Collections.singletonList(issue));

        // Act & Assert
        mockMvc.perform(get("/api/issues/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("ISSUED"));
    }

    @Test
    public void whenIssueBook_shouldReturnCreated() throws Exception {
        // Arrange
        UserBookIssue issueToCreate = new UserBookIssue(); // In a real test, you'd set the user, book, etc.
        UserBookIssue savedIssue = new UserBookIssue();
        savedIssue.setStatus("ISSUED");
        savedIssue.setIssueDate(LocalDate.now());

        when(userBookIssueService.issueBook(any(UserBookIssue.class))).thenReturn(savedIssue);

        // Act & Assert
        mockMvc.perform(post("/api/issues/issue")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(issueToCreate)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("ISSUED"));
    }

    @Test
    public void whenReturnBook_withExistingIssue_shouldReturnOk() throws Exception {
        // Arrange
        UserBookIssue returnedIssue = new UserBookIssue();
        returnedIssue.setStatus("RETURNED");
        when(userBookIssueService.returnBook(1L)).thenReturn(Optional.of(returnedIssue));

        // Act & Assert
        mockMvc.perform(put("/api/issues/return/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("RETURNED"));
    }

    @Test
    public void whenReturnBook_withNonExistentIssue_shouldReturnNotFound() throws Exception {
        // Arrange
        when(userBookIssueService.returnBook(1L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(put("/api/issues/return/1"))
                .andExpect(status().isNotFound());
    }
}