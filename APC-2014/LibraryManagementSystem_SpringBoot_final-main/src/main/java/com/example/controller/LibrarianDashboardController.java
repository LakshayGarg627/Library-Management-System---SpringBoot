package com.example.controller;

import com.example.entity.*;
import com.example.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/librarian")
public class LibrarianDashboardController {

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserBookIssueService userBookIssueService;

    @Autowired
    private LibrarianService librarianService;

    private boolean isLibrarian(HttpSession session) {
        return session.getAttribute("librarian") != null;
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        if (!isLibrarian(session)) return "redirect:/login";
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("books", bookService.getAllBooks());
        return "librarian_home";
    }

     @GetMapping("/manage-books")
    public String manageBooks(Model model, HttpSession session) {
        if (!isLibrarian(session)) return "redirect:/login";
        
        // THIS IS THE FIX:
        // Check if a 'newBook' object was passed back from a failed submission.
        // If not, then create a fresh one.
        if (!model.containsAttribute("newBook")) {
            Book newBook = new Book();
            newBook.setCategory(new Category());
            model.addAttribute("newBook", newBook);
        }

        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("categories", categoryService.getAllCategories());
        
        return "manage_books";
    }

    @GetMapping("/manage-categories")
    public String manageCategories(Model model, HttpSession session) {
        if (!isLibrarian(session)) return "redirect:/login";
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("newCategory", new Category());
        return "manage_categories";
    }

    @GetMapping("/issue-book")
    public String issueBook(Model model, HttpSession session) {
        if (!isLibrarian(session)) return "redirect:/login";
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("newIssue", new UserBookIssue());
        return "issue_book";
    }

    @GetMapping("/return-book")
public String returnBook(Model model, HttpSession session) {
    if (!isLibrarian(session)) return "redirect:/login";
    model.addAttribute("issuedBooks", userBookIssueService.getIssuesByStatus("ISSUED"));
    return "return_book";
}

    @GetMapping("/profile")
    public String profile(Model model, HttpSession session) {
        Librarian sessionLibrarian = (Librarian) session.getAttribute("librarian");
        if (sessionLibrarian == null) return "redirect:/login";

        Optional<Librarian> librarianOpt = librarianService.getLibrarianById(sessionLibrarian.getId());
        if (librarianOpt.isPresent()) {
            List<UserBookIssue> issuedBooks = userBookIssueService.getIssuesByLibrarianId(sessionLibrarian.getId());
            model.addAttribute("librarian", librarianOpt.get());
            model.addAttribute("issuedBooks", issuedBooks);
            return "librarian_profile";
        }
        return "redirect:/login";
    }
}
