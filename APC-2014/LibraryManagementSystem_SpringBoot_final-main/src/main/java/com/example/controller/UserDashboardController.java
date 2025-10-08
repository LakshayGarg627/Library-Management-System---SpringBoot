package com.example.controller;

import com.example.entity.Book;
import com.example.entity.User;
import com.example.entity.UserBookIssue;
import com.example.service.BookService;
import com.example.service.UserBookIssueService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/user")
public class UserDashboardController {

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserBookIssueService userBookIssueService;

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "user_home";
    }

    @GetMapping("/profile")
    public String profile(Model model, HttpSession session) {
        User sessionUser = (User) session.getAttribute("user");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userService.getUserById(sessionUser.getId());
        if (userOpt.isPresent()) {
            List<UserBookIssue> issuedBooks = userBookIssueService.getIssuesByUserId(sessionUser.getId());
            model.addAttribute("user", userOpt.get());
            model.addAttribute("issuedBooks", issuedBooks);
            return "user_profile";
        }

        return "redirect:/login";
    }
}
