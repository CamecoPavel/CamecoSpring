package com.example.rentalservice.service;

import com.example.rentalservice.model.Category;
import com.example.rentalservice.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category create(Category category) {

        if (category.getName() == null || category.getName().isBlank()) {
            throw new RuntimeException("Category name is required");
        }

        return categoryRepository.save(category);
    }
}