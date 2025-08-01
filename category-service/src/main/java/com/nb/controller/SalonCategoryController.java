package com.nb.controller;

import com.nb.dto.SalonDto;
import com.nb.modal.Category;
import com.nb.service.CategoryService;
import com.nb.service.client.SalonFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories/salon-owner")
public class SalonCategoryController {

    private final CategoryService categoryService;
    private final SalonFeignClient salonFeignClient;

    @PostMapping()
    public ResponseEntity<Category> createCategory(@RequestBody Category category,
                                                   @RequestHeader("Authorization") String jwt) throws Exception {
        SalonDto salonDto=salonFeignClient.getSalonByOwnerId(jwt).getBody();
        Category Category=categoryService.saveCategory(category,salonDto);
        return new ResponseEntity<>(Category, HttpStatus.CREATED);
    }

    //category id =id     ->!
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id,
                                                 @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDto salonDto=salonFeignClient.getSalonByOwnerId(jwt).getBody();

      categoryService.deleteCategoryById(id,salonDto.getId());
        return ResponseEntity.ok("Category deleted succesfully");
    }

    @GetMapping("/salon/{salonId}/{categoryId}")
    public ResponseEntity<Category> getCategoriesByIdAndSalon(
            @PathVariable Long salonId
, @PathVariable("categoryId") Long categoryId) throws Exception {
        Category category=categoryService.findByIdAndSalonId(categoryId,salonId);

        return ResponseEntity.ok(category);
    }


}
