package com.example.repository;

import com.example.entity.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class CategoryRepositoryTests {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CategoryRepository categoryRepository;

    @BeforeEach
    void setUp() {
        Category category = new Category("Science Fiction");
        entityManager.persistAndFlush(category);
    }

    @Test
    public void whenFindByNameIgnoreCase_thenReturnCategory() {
        // Act
        Optional<Category> foundCategory = categoryRepository.findByNameIgnoreCase("science fiction");

        // Assert
        assertThat(foundCategory).isPresent();
        assertThat(foundCategory.get().getName()).isEqualTo("Science Fiction");
    }

    @Test
    public void whenFindByNameIgnoreCase_withNonExistentName_thenReturnEmpty() {
        // Act
        Optional<Category> foundCategory = categoryRepository.findByNameIgnoreCase("History");

        // Assert
        assertThat(foundCategory).isNotPresent();
    }
}