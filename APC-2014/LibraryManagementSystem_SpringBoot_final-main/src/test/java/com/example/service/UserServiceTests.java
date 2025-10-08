package com.example.service;

import com.example.entity.User;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTests {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    public void whenLogin_withCorrectCredentials_shouldReturnUser() {
        // Arrange
        User user = new User("John Smith", "john@example.com", "123-456", "pass123");
        when(userRepository.findByEmailAndPassword("john@example.com", "pass123")).thenReturn(Optional.of(user));

        // Act
        Optional<User> result = userService.login("john@example.com", "pass123");

        // Assert
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("John Smith");
    }
}