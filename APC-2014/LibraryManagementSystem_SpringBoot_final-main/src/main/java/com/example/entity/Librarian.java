package com.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "LIBRARIANS")
public class Librarian {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "LIBRARIAN_ID")
    private Long id;

    @Column(name = "NAME", nullable = false, length = 100)
    private String name;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "PASSWORD", nullable = false, length = 100)
    private String password;

    @JsonIgnore
    @OneToMany(mappedBy = "librarian")
    private Set<UserBookIssue> managedIssues = new HashSet<>();

    public Librarian() {}

    public Librarian(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters & Setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Set<UserBookIssue> getManagedIssues() { return managedIssues; }
    
    public void setManagedIssues(Set<UserBookIssue> managedIssues) { this.managedIssues = managedIssues; }

    @Override
    public String toString() {
        return "---LIBRARIAN DETAILS---\n" +
               "Name: " + name + "\n" +
               "Email: " + email + "\n";
    }
}
