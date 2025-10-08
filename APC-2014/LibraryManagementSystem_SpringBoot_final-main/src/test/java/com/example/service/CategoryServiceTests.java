package com.example.service;

import com.example.entity.Category;
import com.example.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTests {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    public void whenAddCategory_andCategoryDoesNotExist_shouldSaveAndReturnCategory() {
        // Arrange
        when(categoryRepository.findByNameIgnoreCase("New Category")).thenReturn(Optional.empty());

        Category categoryToSave = new Category("New Category");
        when(categoryRepository.save(any(Category.class))).thenReturn(categoryToSave);

        // Act
        Category savedCategory = categoryService.addCategory("New Category");

        // Assert
        assertThat(savedCategory).isNotNull();
        assertThat(savedCategory.getName()).isEqualTo("New Category");
        verify(categoryRepository, times(1)).save(any(Category.class));
    }

    @Test
    public void whenAddCategory_andCategoryExists_shouldNotSaveAndReturnExisting() {
        // Arrange
        Category existingCategory = new Category("Existing Category");
        when(categoryRepository.findByNameIgnoreCase("Existing Category")).thenReturn(Optional.of(existingCategory));

        // Act
        Category resultCategory = categoryService.addCategory("Existing Category");

        // Assert
        assertThat(resultCategory).isNotNull();
        assertThat(resultCategory.getName()).isEqualTo("Existing Category");
        verify(categoryRepository, never()).save(any(Category.class)); // Verify save was NOT called
    }
}