package com.example.controller;

import com.example.entity.Librarian;
import com.example.service.LibrarianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/librarians")
public class LibrarianController {

    @Autowired
    private LibrarianService librarianService;

    @GetMapping
@ResponseBody
public List<Librarian> getAllLibrarians() {
    return librarianService.getAllLibrarians();
}

    @GetMapping("/{id}")
    public ResponseEntity<Librarian> getLibrarianById(@PathVariable Long id) {
        return librarianService.getLibrarianById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
@PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, HttpSession session, RedirectAttributes redirectAttributes) {
        Optional<Librarian> librarianOptional = librarianService.login(email, password);
        if (librarianOptional.isPresent()) {
            session.setAttribute("librarian", librarianOptional.get());
            // THIS IS THE FIX: Redirect to the new home page, not the old dashboard
            return "redirect:/librarian/home";
        } else {
            redirectAttributes.addFlashAttribute("error", "Invalid credentials");
            return "redirect:/login";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/login";
    }

    @PutMapping("/{id}")
    public ResponseEntity<Librarian> updateLibrarian(@PathVariable Long id, @RequestBody Librarian librarianDetails) {
        Librarian updatedLibrarian = librarianService.updateLibrarian(id, librarianDetails);
        if (updatedLibrarian != null) {
            return ResponseEntity.ok(updatedLibrarian);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLibrarian(@PathVariable Long id) {
        if (librarianService.getLibrarianById(id).isPresent()) {
            librarianService.deleteLibrarian(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
     @PostMapping
    @ResponseBody
    public ResponseEntity<Librarian> addLibrarian(@RequestBody Librarian librarian) {
        Librarian newLibrarian = librarianService.addLibrarian(librarian);
        return new ResponseEntity<>(newLibrarian, HttpStatus.CREATED);
    }
}    