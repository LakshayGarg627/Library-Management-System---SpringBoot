package com.example.controller;

import com.example.entity.Librarian;
import com.example.service.LibrarianService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LibrarianController.class)
public class LibrarianControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LibrarianService librarianService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void whenLogin_withCorrectCredentials_thenReturnOk() throws Exception {
        Librarian librarian = new Librarian("Admin", "admin@example.com", "pass");
        when(librarianService.login("admin@example.com", "pass")).thenReturn(Optional.of(librarian));

        String loginRequestJson = "{\"email\":\"admin@example.com\", \"password\":\"pass\"}";

        mockMvc.perform(post("/api/librarians/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginRequestJson))
                .andExpect(status().isOk());
    }

    @Test
    public void whenLogin_withIncorrectCredentials_thenReturnUnauthorized() throws Exception {
        when(librarianService.login("admin@example.com", "wrong")).thenReturn(Optional.empty());

        String loginRequestJson = "{\"email\":\"admin@example.com\", \"password\":\"wrong\"}";

        mockMvc.perform(post("/api/librarians/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginRequestJson))
                .andExpect(status().isUnauthorized());
    }
}