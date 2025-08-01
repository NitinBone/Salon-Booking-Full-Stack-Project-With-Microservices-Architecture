package com.nb.service.impl;

import com.nb.dto.SalonDto;
import com.nb.modal.Category;
import com.nb.repository.CategoryRepository;
import com.nb.service.CategoryService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CatehoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category saveCategory(Category category, SalonDto salonDto) {
        Category newCategory=new Category();
        newCategory.setName(category.getName());
        newCategory.setImage(category.getImage());
        newCategory.setSalonId(salonDto.getId());

        return categoryRepository.save(newCategory);
    }

    @Override
    public List<Category> getAllCategories() {
        return List.of();
    }

    @Override
    public Set<Category> getAllCategoriesBySalon(Long id) {
        return categoryRepository.findBySalonId(id);
    }

    @Override
    public Category getCategoryById(Long id) throws Exception {
       Category category=categoryRepository.findById(id).orElseThrow(null);
       if(category==null){
           throw new Exception("category not exist with id"+id);
       }
       return category;
    }

    @Override
    public Category updateCategory(Long id, Category category) throws Exception {
        return null;
    }

    @Override
    public void deleteCategoryById(Long id, Long salonDtoId) throws Exception {

    }

    @Override
    public Category findByIdAndSalonId(Long id, Long salonId) throws Exception {
        Category category= categoryRepository.findByIdAndSalonId(id, salonId);
        if(category==null){
            throw new Exception("category not found..");
        }
        return category;
    }

//    @Override
//    public void deleteCategory(Long id) throws Exception {
//        Category category=getCategoryById(id);
//        categoryRepository.deleteById(id);
//    }
}
