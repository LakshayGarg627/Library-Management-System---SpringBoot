package com.example.service; // Match your project's package structure

import com.example.entity.Category;
import com.example.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    /**
     * Adds a new category only if it doesn't already exist.
     */
    public Category addCategory(String categoryName) {
        // First, check if a category with this name already exists (case-insensitive)
        Optional<Category> existingCategory = categoryRepository.findByNameIgnoreCase(categoryName);

        if (existingCategory.isPresent()) {
            System.out.println("Category '" + categoryName + "' already exists.");
            return existingCategory.get(); // Return the existing one
        } else {
            // If it doesn't exist, create and save the new one
            Category newCategory = new Category(categoryName);
            return categoryRepository.save(newCategory);
        }
    }

    /**
     * Retrieves a category by its ID.
     */
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }
    
    /**
     * Retrieves a category by its name.
     */
    public Optional<Category> getCategoryByName(String name) {
        return categoryRepository.findByNameIgnoreCase(name);
    }

    /**
     * Retrieves all categories.
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Updates a category's name.
     */
    public Category updateCategory(Long id, String newName) {
        return categoryRepository.findById(id)
                .map(category -> {
                    category.setName(newName);
                    return categoryRepository.save(category);
                })
                .orElse(null); // Or throw an exception
    }

    /**
     * Deletes a category by its ID.
     */
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}