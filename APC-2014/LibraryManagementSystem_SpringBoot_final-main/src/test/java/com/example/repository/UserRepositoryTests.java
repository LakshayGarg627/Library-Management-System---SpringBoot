package com.example.repository;

import com.example.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserRepositoryTests {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        User user = new User("John Doe", "john.doe@example.com", "1234567890", "password123");
        entityManager.persistAndFlush(user);
    }

    @Test
    public void whenFindByEmailAndPassword_withCorrectCredentials_thenReturnUser() {
        // Act
        Optional<User> foundUser = userRepository.findByEmailAndPassword("john.doe@example.com", "password123");

        // Assert
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getName()).isEqualTo("John Doe");
    }

    @Test
    public void whenFindByEmailAndPassword_withIncorrectEmail_thenReturnEmpty() {
        // Act
        Optional<User> foundUser = userRepository.findByEmailAndPassword("jane.doe@example.com", "password123");

        // Assert
        assertThat(foundUser).isNotPresent();
    }
}