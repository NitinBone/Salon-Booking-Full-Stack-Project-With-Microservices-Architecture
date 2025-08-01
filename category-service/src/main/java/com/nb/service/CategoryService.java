package com.nb.service;

import com.nb.dto.SalonDto;
import com.nb.modal.Category;

import java.util.List;
import java.util.Set;

public interface CategoryService {

    // Create or Update a Category
    Category saveCategory(Category category, SalonDto salon);

    // Get all Categories
    List<Category> getAllCategories();

    Set<Category> getAllCategoriesBySalon(Long id);

    // Get Category by ID
    Category getCategoryById(Long id) throws Exception;

    Category updateCategory(Long id,Category category) throws Exception;

    // Delete Category by ID
    void deleteCategoryById(Long id, Long salonDtoId) throws Exception;

    Category findByIdAndSalonId(Long id,Long salonId) throws Exception;
}
