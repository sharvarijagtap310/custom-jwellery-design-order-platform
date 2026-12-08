
package com.sharvari.jwellery.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.entity.Category;
import com.sharvari.jwellery.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Add a new category
    public Category addCategory(Category category) {

        if (category.getName() == null ||
            category.getName().trim().isEmpty()) {
            throw new RuntimeException("Category name is required!");
        }

        if (categoryRepository.existsByNameIgnoreCase(category.getName().trim())) {
            throw new RuntimeException("Category already exists!");
        }

        category.setName(category.getName().trim());

        return categoryRepository.save(category);
    }

    // Get all categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Get category by ID
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found!"));
    }

    // Update category
    public Category updateCategory(Long id, Category updatedCategory) {

        Category category = getCategoryById(id);

        if (updatedCategory.getName() == null ||
            updatedCategory.getName().trim().isEmpty()) {
            throw new RuntimeException("Category name is required!");
        }

        String newName = updatedCategory.getName().trim();

        if (!category.getName().equalsIgnoreCase(newName) &&
            categoryRepository.existsByNameIgnoreCase(newName)) {
            throw new RuntimeException("Category already exists!");
        }

        category.setName(newName);
        category.setDescription(updatedCategory.getDescription());
        category.setActive(updatedCategory.isActive());

        return categoryRepository.save(category);
    }

    // Delete category
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
